package school.hei.fm.endpoint.rest;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Slf4j
public class InternalToRestExceptionHandler {
  @ExceptionHandler(value = {Exception.class})
  ResponseEntity<Object> handleDefault(Exception e) {
    log.error("Internal error", e);
    return new ResponseEntity<>(toRest(e, INTERNAL_SERVER_ERROR), INTERNAL_SERVER_ERROR);
  }

  @ExceptionHandler(value = {IllegalArgumentException.class})
  ResponseEntity<Object> handleIllegalArgument(IllegalArgumentException e) {
    log.error("Internal error", e);
    return new ResponseEntity<>(toRest(e, BAD_REQUEST), BAD_REQUEST);
  }

  private static Map<String, String> toRest(Exception e, HttpStatus httpStatus) {
    return Map.of(
        "type", httpStatus.toString(),
        "message", e.getMessage());
  }
}
