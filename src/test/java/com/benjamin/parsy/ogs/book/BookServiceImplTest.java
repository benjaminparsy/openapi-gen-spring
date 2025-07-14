package com.benjamin.parsy.ogs.book;

import com.benjamin.parsy.ogs.author.Author;
import com.benjamin.parsy.ogs.author.AuthorServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class BookServiceImplTest {

    @Autowired
    private BookServiceImpl bookService;

    @Autowired
    private AuthorServiceImpl authorService;

    @Test
    void givenBookWhenSaveThenReturnId() {

        // Given
        Author author = new Author();
        author.setName("Jean");
        author.setNationality("French");
        author.setBirthYear(1979);
        authorService.save(author);

        Book book = new Book();
        book.setTitle("title");
        book.setPublicationYear(2019);
        book.setGenre("genre");
        book.setIsbn("isbn");
        book.setAuthor(author);

        // When
        bookService.save(book);

        // Then
        assertNotNull(book.getId());
        assertNotNull(book.getCreatedDate());
        assertNotNull(book.getUpdatedDate());

    }

}