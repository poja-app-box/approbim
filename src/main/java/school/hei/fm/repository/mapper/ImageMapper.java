package school.hei.fm.repository.mapper;

import org.springframework.stereotype.Component;
import school.hei.fm.model.Image;

@Component
public class ImageMapper {
  public Image toDomain(school.hei.fm.repository.model.Image entity) {
    return new Image(
        entity.getId(), entity.getEmail(), entity.getFilename(), entity.getUploadedAt());
  }

  public school.hei.fm.repository.model.Image toEntity(Image domain) {
    return new school.hei.fm.repository.model.Image(
        domain.id(), domain.email(), domain.filename(), domain.uploadedAt());
  }
}
