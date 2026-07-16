package school.hei.fm.endpoint.rest.controller;

import static org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE;

import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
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

  @PostMapping(value = "/files", consumes = MULTIPART_FORM_DATA_VALUE)
  public Image uploadFile(
      @RequestPart("file") MultipartFile multipartFile, @RequestPart("email") String email) {
    return service.uploadFile(multipartFile, email);
  }
}
