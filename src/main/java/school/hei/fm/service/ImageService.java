package school.hei.fm.service;

import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import school.hei.fm.model.Image;
import school.hei.fm.repository.ImageRepository;
import school.hei.fm.repository.mapper.ImageMapper;

@Service
@AllArgsConstructor
public class ImageService {
  private final ImageRepository repository;
  private final ImageMapper mapper;

  public List<Image> findAll() {
    var pageable = PageRequest.of(0, 50);
    return repository.findAll(pageable).stream().map(mapper::toDomain).toList();
  }
}
