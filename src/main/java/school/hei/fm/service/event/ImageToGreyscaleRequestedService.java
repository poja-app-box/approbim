package school.hei.fm.service.event;

import jakarta.mail.internet.InternetAddress;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.function.Consumer;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import school.hei.fm.endpoint.event.model.ImageToGreyscaleRequested;
import school.hei.fm.file.bucket.BucketComponent;
import school.hei.fm.mail.Email;
import school.hei.fm.mail.Mailer;
import school.hei.fm.model.Image;
import school.hei.fm.service.ImageService;
import school.hei.fm.service.ImageToGreyscale;

@Slf4j
@Service
@AllArgsConstructor
public class ImageToGreyscaleRequestedService implements Consumer<ImageToGreyscaleRequested> {
  private static final Duration GREYSCALE_IMAGE_URL_EXPIRATION_PERIOD = Duration.ofDays(1);
  private static final String MAIL_TEMPLATE =
      """
      <html>
        <body>
          <p>Hello,</p>
          <p>Your image has been successfully converted to greyscale and uploaded.</p>
          <div>
            <a href="%s">Download</a>
          </div>
          <p>Thank you for using our service!</p>
        </body>
      """;

  private final Mailer mailer;
  private final ImageService imageService;
  private final ImageToGreyscale imageToGreyscale;
  private final BucketComponent bucketComponent;

  @Override
  @SneakyThrows
  public void accept(ImageToGreyscaleRequested event) {
    var imageOpt = imageService.findById(event.getImageId());

    if (imageOpt.isEmpty()) {
      log.error("Image not found with id {}", event.getImageId());
      return;
    }

    var image = imageOpt.get();

    var greyscaleImageUrl = toGreyscale(image);

    var email = image.email();
    var recipientAddress = new InternetAddress(email);

    var mailSubject = "File uploaded by " + email;
    var mailBody = String.format(MAIL_TEMPLATE, greyscaleImageUrl);
    mailer.accept(
        new Email(recipientAddress, List.of(), List.of(), mailSubject, mailBody, List.of()));
  }

  private URL toGreyscale(Image image) {
    var imageFile = bucketComponent.download(image.getS3FileKey());
    var greyscaleImageFile = imageToGreyscale.toGreyscale(imageFile);

    bucketComponent.upload(greyscaleImageFile, image.getS3FileKey());

    return bucketComponent.presign(image.getS3FileKey(), GREYSCALE_IMAGE_URL_EXPIRATION_PERIOD);
  }
}
