package itk.academy.tasks.controller.errors;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.Instant;

@Getter
@ToString
@AllArgsConstructor
public class ApiError {
    private final int code;
    private final String message;
    private final Instant timestamp = Instant.now();
}