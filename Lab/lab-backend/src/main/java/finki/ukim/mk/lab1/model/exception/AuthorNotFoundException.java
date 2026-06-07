package finki.ukim.mk.lab1.model.exception;

public class AuthorNotFoundException extends RuntimeException {
    public AuthorNotFoundException(Long id) {
        super(String.format("Author with id %d does not exist!", id));
    }
}
