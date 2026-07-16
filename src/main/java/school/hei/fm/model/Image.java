package school.hei.fm.model;

import java.time.Instant;

public record Image(String id, String email, String filename, Instant uploadedAt) {}
