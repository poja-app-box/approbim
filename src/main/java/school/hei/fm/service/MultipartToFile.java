package school.hei.fm.service;

import static java.io.File.createTempFile;
import static java.util.Objects.requireNonNull;

import java.io.File;
import java.io.IOException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Component
public class MultipartToFile {
  public File toFile(MultipartFile multipartFile) {
    try {
      var tempFile = createTempFile(requireNonNull(multipartFile.getOriginalFilename()), null);
      multipartFile.transferTo(tempFile);
      return tempFile;
    } catch (IOException e) {
      log.error("Failed to convert MultipartFile to File");
      throw new RuntimeException(e);
    }
  }
}
