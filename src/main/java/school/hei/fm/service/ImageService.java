package school.hei.fm.service;

import static java.time.Instant.now;
import static java.util.UUID.randomUUID;

import java.util.List;
import java.util.Optional;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import school.hei.fm.endpoint.event.EventProducer;
import school.hei.fm.endpoint.event.model.ImageToGreyscaleRequested;
import school.hei.fm.file.bucket.BucketComponent;
import school.hei.fm.model.Image;
import school.hei.fm.repository.ImageRepository;
import school.hei.fm.repository.mapper.ImageMapper;
import school.hei.fm.service.validator.ImageFileValidator;

@Service
@AllArgsConstructor
public class ImageService {
  private final ImageRepository repository;
  private final ImageMapper mapper;
  private final ImageFileValidator validator;

  private final BucketComponent bucketComponent;
  private final MultipartToFile multipartToFile;
  private final EventProducer<ImageToGreyscaleRequested> eventProducer;

  public List<Image> findAll() {
    var pageable = PageRequest.of(0, 50);
    return repository.findAll(pageable).stream().map(mapper::toDomain).toList();
  }

  public Image uploadFile(MultipartFile multipartFile, String email) {
    var image =
        new Image(randomUUID().toString(), email, multipartFile.getOriginalFilename(), now());

    var file = multipartToFile.toFile(multipartFile);

    validator.accept(file);

    bucketComponent.upload(file, image.getS3FileKey());

    var entity = mapper.toEntity(image);
    var saved = mapper.toDomain(repository.save(entity));

    eventProducer.accept(List.of(new ImageToGreyscaleRequested(saved.id())));

    return saved;
  }

  public Optional<Image> findById(String imageId) {
    return repository.findById(imageId).map(mapper::toDomain);
  }
}
