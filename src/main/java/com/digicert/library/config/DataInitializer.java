package com.digicert.library.config;

import com.digicert.library.model.Book;
import com.digicert.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Data initializer to populate the database with sample books
 * 
 * This component runs after the application starts and ensures
 * sample data is loaded into the database.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only initialize if database is empty
        if (bookRepository.count() == 0) {
            initializeSampleData();
        }
    }

    private void initializeSampleData() {
        // Sample books data
        Book[] sampleBooks = {
            new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5"),
            new Book("To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4"),
            new Book("1984", "George Orwell", "978-0-452-28423-4"),
            new Book("Pride and Prejudice", "Jane Austen", "978-0-14-143951-8"),
            new Book("The Catcher in the Rye", "J.D. Salinger", "978-0-316-76948-0"),
            new Book("Lord of the Flies", "William Golding", "978-0-571-05686-9"),
            new Book("The Hobbit", "J.R.R. Tolkien", "978-0-547-92822-7"),
            new Book("Harry Potter and the Philosopher's Stone", "J.K. Rowling", "978-0-7475-3269-9"),
            new Book("The Chronicles of Narnia", "C.S. Lewis", "978-0-06-447119-0"),
            new Book("Dune", "Frank Herbert", "978-0-441-17271-9"),
            new Book("The Handmaid's Tale", "Margaret Atwood", "978-0-385-49081-8"),
            new Book("Sapiens: A Brief History of Humankind", "Yuval Noah Harari", "978-0-06-231609-7"),
            new Book("The Art of War", "Sun Tzu", "978-1-59030-963-7"),
            new Book("Clean Code", "Robert C. Martin", "978-0-13-235088-4"),
            new Book("Design Patterns", "Gang of Four", "978-0-201-63361-0")
        };

        // Set additional properties for each book
        sampleBooks[0].setDescription("A classic American novel set in the Jazz Age, exploring themes of wealth, love, and the American Dream.");
        sampleBooks[0].setPublicationYear(1925);
        sampleBooks[0].setGenre("Fiction");
        sampleBooks[0].setPageCount(180);

        sampleBooks[1].setDescription("A gripping tale of racial injustice and childhood innocence in the American South.");
        sampleBooks[1].setPublicationYear(1960);
        sampleBooks[1].setGenre("Fiction");
        sampleBooks[1].setPageCount(281);

        sampleBooks[2].setDescription("A dystopian social science fiction novel about totalitarian control and surveillance.");
        sampleBooks[2].setPublicationYear(1949);
        sampleBooks[2].setGenre("Science Fiction");
        sampleBooks[2].setPageCount(328);

        sampleBooks[3].setDescription("A romantic novel of manners that critiques the British landed gentry.");
        sampleBooks[3].setPublicationYear(1813);
        sampleBooks[3].setGenre("Romance");
        sampleBooks[3].setPageCount(432);

        sampleBooks[4].setDescription("A coming-of-age story about teenage rebellion and alienation.");
        sampleBooks[4].setPublicationYear(1951);
        sampleBooks[4].setGenre("Fiction");
        sampleBooks[4].setPageCount(277);
        sampleBooks[4].setIsAvailable(false);

        sampleBooks[5].setDescription("A novel about a group of British boys stranded on an uninhabited island.");
        sampleBooks[5].setPublicationYear(1954);
        sampleBooks[5].setGenre("Fiction");
        sampleBooks[5].setPageCount(224);

        sampleBooks[6].setDescription("A fantasy novel about a hobbit who goes on an unexpected journey.");
        sampleBooks[6].setPublicationYear(1937);
        sampleBooks[6].setGenre("Fantasy");
        sampleBooks[6].setPageCount(310);

        sampleBooks[7].setDescription("The first book in the Harry Potter series about a young wizard.");
        sampleBooks[7].setPublicationYear(1997);
        sampleBooks[7].setGenre("Fantasy");
        sampleBooks[7].setPageCount(223);

        sampleBooks[8].setDescription("A series of fantasy novels about children who discover the magical world of Narnia.");
        sampleBooks[8].setPublicationYear(1950);
        sampleBooks[8].setGenre("Fantasy");
        sampleBooks[8].setPageCount(767);

        sampleBooks[9].setDescription("A science fiction epic set on the desert planet Arrakis.");
        sampleBooks[9].setPublicationYear(1965);
        sampleBooks[9].setGenre("Science Fiction");
        sampleBooks[9].setPageCount(688);
        sampleBooks[9].setIsAvailable(false);

        sampleBooks[10].setDescription("A dystopian novel about a totalitarian society where women are subjugated.");
        sampleBooks[10].setPublicationYear(1985);
        sampleBooks[10].setGenre("Dystopian Fiction");
        sampleBooks[10].setPageCount(311);

        sampleBooks[11].setDescription("An exploration of how Homo sapiens came to dominate the world.");
        sampleBooks[11].setPublicationYear(2011);
        sampleBooks[11].setGenre("Non-fiction");
        sampleBooks[11].setPageCount(443);

        sampleBooks[12].setDescription("An ancient Chinese military treatise on strategy and warfare.");
        sampleBooks[12].setPublicationYear(-500);
        sampleBooks[12].setGenre("Philosophy");
        sampleBooks[12].setPageCount(273);

        sampleBooks[13].setDescription("A handbook of agile software craftsmanship focusing on writing clean, maintainable code.");
        sampleBooks[13].setPublicationYear(2008);
        sampleBooks[13].setGenre("Technology");
        sampleBooks[13].setPageCount(464);

        sampleBooks[14].setDescription("A book describing reusable solutions to commonly occurring problems in software design.");
        sampleBooks[14].setPublicationYear(1994);
        sampleBooks[14].setGenre("Technology");
        sampleBooks[14].setPageCount(395);
        sampleBooks[14].setIsAvailable(false);

        // Save all books to database
        for (Book book : sampleBooks) {
            bookRepository.save(book);
        }

        System.out.println("✅ Sample data initialized with " + sampleBooks.length + " books");
    }
}
