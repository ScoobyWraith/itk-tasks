package itk.academy.tasks.exception;

public class Conflict extends BaseApiException {
    public Conflict(String message, Object... args) {
        super(409, message, args);
    }
}
