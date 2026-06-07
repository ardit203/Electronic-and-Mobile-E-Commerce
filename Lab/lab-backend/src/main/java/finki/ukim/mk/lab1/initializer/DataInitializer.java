package finki.ukim.mk.lab1.initializer;

import finki.ukim.mk.lab1.model.domain.Author;
import finki.ukim.mk.lab1.model.domain.Book;
import finki.ukim.mk.lab1.model.domain.Country;
import finki.ukim.mk.lab1.model.enums.Category;
import finki.ukim.mk.lab1.model.enums.State;
import finki.ukim.mk.lab1.repository.AuthorRepository;
import finki.ukim.mk.lab1.repository.BookRepository;
import finki.ukim.mk.lab1.repository.CountryRepository;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

//@Profile("test")
//@Component
@AllArgsConstructor
public class DataInitializer {

    private final CountryRepository countryRepository;
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @PostConstruct
    public void init() {
        System.out.println("init got executed");
//        countryRepository.deleteAll();
//        authorRepository.deleteAll();
//        bookRepository.deleteAll();


        if (countryRepository.count() > 0) {
            return;
        }

        Country uk = new Country();
        uk.setName("United Kingdom");
        uk.setContinent("Europe");

        Country usa = new Country();
        usa.setName("United States");
        usa.setContinent("North America");

        Country germany = new Country();
        germany.setName("Germany");
        germany.setContinent("Europe");

        Country france = new Country();
        france.setName("France");
        france.setContinent("Europe");

        Country japan = new Country();
        japan.setName("Japan");
        japan.setContinent("Asia");

        List<Country> countries = List.of(uk, usa, germany, france, japan);
        countryRepository.saveAll(countries);

        Author orwell = new Author();
        orwell.setName("George");
        orwell.setSurname("Orwell");
        orwell.setCountry(uk);

        Author hemingway = new Author();
        hemingway.setName("Ernest");
        hemingway.setSurname("Hemingway");
        hemingway.setCountry(usa);

        Author goethe = new Author();
        goethe.setName("Johann");
        goethe.setSurname("Goethe");
        goethe.setCountry(germany);

        Author hugo = new Author();
        hugo.setName("Victor");
        hugo.setSurname("Hugo");
        hugo.setCountry(france);

        Author murakami = new Author();
        murakami.setName("Haruki");
        murakami.setSurname("Murakami");
        murakami.setCountry(japan);

        List<Author> authors = List.of(orwell, hemingway, goethe, hugo, murakami);
        authorRepository.saveAll(authors);

        Book book1 = new Book();
        book1.setName("1984");
        book1.setCategory(Category.NOVEL);
        book1.setAuthor(orwell);
        book1.setState(State.GOOD);
        book1.setAvailableCopies(5);

        Book book2 = new Book();
        book2.setName("The Old Man and the Sea");
        book2.setCategory(Category.CLASSICS);
        book2.setAuthor(hemingway);
        book2.setState(State.GOOD);
        book2.setAvailableCopies(3);

        Book book3 = new Book();
        book3.setName("Faust");
        book3.setCategory(Category.DRAMA);
        book3.setAuthor(goethe);
        book3.setState(State.BAD);
        book3.setAvailableCopies(1);

        Book book4 = new Book();
        book4.setName("Les Misérables");
        book4.setCategory(Category.HISTORY);
        book4.setAuthor(hugo);
        book4.setState(State.GOOD);
        book4.setAvailableCopies(4);

        Book book5 = new Book();
        book5.setName("Kafka on the Shore");
        book5.setCategory(Category.FANTASY);
        book5.setAuthor(murakami);
        book5.setState(State.GOOD);
        book5.setAvailableCopies(6);

        List<Book> books = List.of(book1, book2, book3, book4, book5);
        bookRepository.saveAll(books);
    }
}