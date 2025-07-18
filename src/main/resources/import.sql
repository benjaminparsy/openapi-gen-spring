-- @formatter:off

-- Author inserts
INSERT INTO author (name, nationality, birth_year) VALUES ('George Orwell', 'British', 1903);
INSERT INTO author (name, nationality, birth_year) VALUES ('Aldous Huxley', 'British', 1894);
INSERT INTO author (name, nationality, birth_year) VALUES ('Ray Bradbury', 'American', 1920);
INSERT INTO author (name, nationality, birth_year) VALUES ('Margaret Atwood', 'Canadian', 1939);
INSERT INTO author (name, nationality, birth_year) VALUES ('Philip K. Dick', 'American', 1928);
INSERT INTO author (name, nationality, birth_year) VALUES ('Ursula K. Le Guin', 'American', 1929);
INSERT INTO author (name, nationality, birth_year) VALUES ('Isaac Asimov', 'American', 1920);
INSERT INTO author (name, nationality, birth_year) VALUES ('Frank Herbert', 'American', 1920);
INSERT INTO author (name, nationality, birth_year) VALUES ('Jules Verne', 'French', 1828);
INSERT INTO author (name, nationality, birth_year) VALUES ('Mary Shelley', 'British', 1797);

-- Book inserts
INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT '1984', 'Dystopian', 1949, '9780451524935', id FROM author WHERE name = 'George Orwell';
INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Animal Farm', 'Political Satire', 1945, '9780451526342', id FROM author WHERE name = 'George Orwell';

INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Brave New World', 'Science Fiction', 1932, '9780060850524', id FROM author WHERE name = 'Aldous Huxley';
INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Island', 'Utopian Fiction', 1962, '9780061680085', id FROM author WHERE name = 'Aldous Huxley';

INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Fahrenheit 451', 'Dystopian', 1953, '9781451673319', id FROM author WHERE name = 'Ray Bradbury';
INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'The Martian Chronicles', 'Science Fiction', 1950, '9781451678192', id FROM author WHERE name = 'Ray Bradbury';

INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'The Handmaid''s Tale', 'Dystopian', 1985, '9780385490818', id FROM author WHERE name = 'Margaret Atwood';
INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Oryx and Crake', 'Science Fiction', 2003, '9780385721673', id FROM author WHERE name = 'Margaret Atwood';

INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Do Androids Dream of Electric Sheep?', 'Science Fiction', 1968, '9780345404473', id FROM author WHERE name = 'Philip K. Dick';
INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Ubik', 'Science Fiction', 1969, '9780345404474', id FROM author WHERE name = 'Philip K. Dick';

INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'A Wizard of Earthsea', 'Fantasy', 1968, '9780547773742', id FROM author WHERE name = 'Ursula K. Le Guin';
INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'The Left Hand of Darkness', 'Science Fiction', 1969, '9780441478125', id FROM author WHERE name = 'Ursula K. Le Guin';

INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Foundation', 'Science Fiction', 1951, '9780553293357', id FROM author WHERE name = 'Isaac Asimov';
INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'I, Robot', 'Science Fiction', 1950, '9780553382563', id FROM author WHERE name = 'Isaac Asimov';

INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Dune', 'Science Fiction', 1965, '9780441013593', id FROM author WHERE name = 'Frank Herbert';
INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Dune Messiah', 'Science Fiction', 1969, '9780441172696', id FROM author WHERE name = 'Frank Herbert';

INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Journey to the Center of the Earth', 'Adventure', 1864, '9780451532152', id FROM author WHERE name = 'Jules Verne';
INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Twenty Thousand Leagues Under the Seas', 'Adventure', 1870, '9780451531698', id FROM author WHERE name = 'Jules Verne';

INSERT INTO book (title, genre, publication_year, isbn, author_id) SELECT 'Frankenstein', 'Gothic Fiction', 1818, '9780486282114', id FROM author WHERE name = 'Mary Shelley';

-- @formatter:on