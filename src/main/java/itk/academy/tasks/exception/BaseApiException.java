package itk.academy.tasks.exception;

import itk.academy.tasks.controller.errors.ApiError;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BaseApiException extends RuntimeException {
    private final ApiError response;

    public BaseApiException(int code, String message, Object... args) {
        response = new ApiError(code, String.format(message, args));
    }

    public ApiError getErrorResponse() {
        return response;
    }

    @Override
    public String getMessage() {
        return response.getMessage();
    }
}
