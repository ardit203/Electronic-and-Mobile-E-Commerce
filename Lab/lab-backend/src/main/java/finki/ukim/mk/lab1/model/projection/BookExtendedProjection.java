package finki.ukim.mk.lab1.model.projection;

public interface BookExtendedProjection extends BookProjection {
    String getAuthorName();

    String getCountryName();
}
