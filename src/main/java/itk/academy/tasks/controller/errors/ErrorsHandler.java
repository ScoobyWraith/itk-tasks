package itk.academy.tasks.controller.errors;

import itk.academy.tasks.exception.BaseApiException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class ErrorsHandler {
    @ExceptionHandler(BaseApiException.class)
    public ResponseEntity<ApiError> handleBaseException(BaseApiException e) {
        ApiError response = e.getErrorResponse();

        log.warn("Api exception: {}", response);

        return ResponseEntity
                .status(response.getCode())
                .body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleAnyException(Exception e) {
        ApiError response = new BaseApiException(500, e.getMessage())
                .getErrorResponse();

        log.warn("Internal error: {}", response, e);

        return ResponseEntity
                .status(response.getCode())
                .body(response);
    }
}
