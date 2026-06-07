package finki.ukim.mk.lab1.model.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) {
        super(String.format("Book with id %d does not exist!", id));
    }
}
