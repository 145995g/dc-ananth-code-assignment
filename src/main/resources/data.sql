-- Insert sample books data
INSERT INTO books (title, author, isbn, description, publication_year, genre, page_count, is_available) VALUES
('The Great Gatsby', 'F. Scott Fitzgerald', '978-0-7432-7356-5', 'A classic American novel set in the Jazz Age, exploring themes of wealth, love, and the American Dream.', 1925, 'Fiction', 180, true),
('To Kill a Mockingbird', 'Harper Lee', '978-0-06-112008-4', 'A gripping tale of racial injustice and childhood innocence in the American South.', 1960, 'Fiction', 281, true),
('1984', 'George Orwell', '978-0-452-28423-4', 'A dystopian social science fiction novel about totalitarian control and surveillance.', 1949, 'Science Fiction', 328, true),
('Pride and Prejudice', 'Jane Austen', '978-0-14-143951-8', 'A romantic novel of manners that critiques the British landed gentry.', 1813, 'Romance', 432, true),
('The Catcher in the Rye', 'J.D. Salinger', '978-0-316-76948-0', 'A coming-of-age story about teenage rebellion and alienation.', 1951, 'Fiction', 277, false),
('Lord of the Flies', 'William Golding', '978-0-571-05686-9', 'A novel about a group of British boys stranded on an uninhabited island.', 1954, 'Fiction', 224, true),
('The Hobbit', 'J.R.R. Tolkien', '978-0-547-92822-7', 'A fantasy novel about a hobbit who goes on an unexpected journey.', 1937, 'Fantasy', 310, true),
('Harry Potter and the Philosopher''s Stone', 'J.K. Rowling', '978-0-7475-3269-9', 'The first book in the Harry Potter series about a young wizard.', 1997, 'Fantasy', 223, true),
('The Chronicles of Narnia', 'C.S. Lewis', '978-0-06-447119-0', 'A series of fantasy novels about children who discover the magical world of Narnia.', 1950, 'Fantasy', 767, true),
('Dune', 'Frank Herbert', '978-0-441-17271-9', 'A science fiction epic set on the desert planet Arrakis.', 1965, 'Science Fiction', 688, false),
('The Handmaid''s Tale', 'Margaret Atwood', '978-0-385-49081-8', 'A dystopian novel about a totalitarian society where women are subjugated.', 1985, 'Dystopian Fiction', 311, true),
('Sapiens: A Brief History of Humankind', 'Yuval Noah Harari', '978-0-06-231609-7', 'An exploration of how Homo sapiens came to dominate the world.', 2011, 'Non-fiction', 443, true),
('The Art of War', 'Sun Tzu', '978-1-59030-963-7', 'An ancient Chinese military treatise on strategy and warfare.', -500, 'Philosophy', 273, true),
('Clean Code', 'Robert C. Martin', '978-0-13-235088-4', 'A handbook of agile software craftsmanship focusing on writing clean, maintainable code.', 2008, 'Technology', 464, true),
('Design Patterns', 'Gang of Four', '978-0-201-63361-0', 'A book describing reusable solutions to commonly occurring problems in software design.', 1994, 'Technology', 395, false);
