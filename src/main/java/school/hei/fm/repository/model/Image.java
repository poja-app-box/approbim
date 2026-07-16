package school.hei.fm.repository.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Table(name = "\"image\"")
@Entity
@Getter
@Setter
public class Image {
  @Id private String id;

  private String email;

  private String filename;

  private Instant uploadedAt;
}
