package school.hei.fm.endpoint.rest.controller;

import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import school.hei.fm.model.Image;
import school.hei.fm.service.ImageService;

@RestController
@AllArgsConstructor
public class ImageController {
  private final ImageService service;

  @GetMapping("/files")
  public List<Image> getFiles() {
    return service.findAll();
  }
}
