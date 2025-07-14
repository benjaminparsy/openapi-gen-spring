package com.benjamin.parsy.ogs.author;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class AuthorServiceImplTest {

    @Autowired
    private AuthorServiceImpl authorService;

    @Test
    void givenAuthorWhenSaveThenReturnId() {

        // Given
        Author author = new Author();
        author.setName("Jean");
        author.setNationality("French");
        author.setBirthYear(1979);

        // When
        authorService.save(author);

        // Then
        assertNotNull(author.getId());
        assertNotNull(author.getCreatedDate());
        assertNotNull(author.getUpdatedDate());

    }

}