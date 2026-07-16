package school.hei.fm.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.Instant;

public record Image(String id, String email, String filename, Instant uploadedAt) {
  @JsonIgnore
  public String getS3FileKey() {
    return id.substring(0, 8) + filename;
  }
}
