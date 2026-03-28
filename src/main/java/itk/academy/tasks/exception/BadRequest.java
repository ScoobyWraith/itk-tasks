package itk.academy.tasks.exception;

public class BadRequest extends BaseApiException {
    public BadRequest(String message, Object... args) {
        super(400, message, args);
    }
}
