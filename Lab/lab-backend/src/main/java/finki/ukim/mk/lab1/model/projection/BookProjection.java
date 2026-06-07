package finki.ukim.mk.lab1.model.projection;

public interface BookProjection {
    Long getId();

    String getName();

    String getCategory();

    String getState();

    Integer getAvailableCopies();
}
