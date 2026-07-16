package school.hei.fm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import school.hei.fm.repository.model.Image;

public interface ImageRepository extends JpaRepository<Image, String> {}
