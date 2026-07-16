package school.hei.fm.service.validator;

import static org.springframework.http.MediaType.IMAGE_JPEG;
import static org.springframework.http.MediaType.IMAGE_PNG;

import java.io.File;
import java.util.function.Consumer;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import school.hei.fm.file.zip.FileTyper;

@Component
@AllArgsConstructor
public class ImageFileValidator implements Consumer<File> {
  private final FileTyper fileTyper;

  @Override
  public void accept(File file) {
    var mediaType = fileTyper.apply(file);
    if (!IMAGE_JPEG.equals(mediaType) && !IMAGE_PNG.equals(mediaType)) {
      throw new IllegalArgumentException(
          "File is not a valid image. Only PNG and JPEG are allowed.");
    }
  }
}
