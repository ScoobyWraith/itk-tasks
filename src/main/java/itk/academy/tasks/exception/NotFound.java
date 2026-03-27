package itk.academy.tasks.exception;

public class NotFound extends BaseApiException {
    public NotFound(String message, Object... args) {
        super(404, message, args);
    }
}
