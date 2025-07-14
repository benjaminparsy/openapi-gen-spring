package com.benjamin.parsy.ogs.book;

import com.benjamin.parsy.ogs.author.Author;
import com.benjamin.parsy.ogs.shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Entity(name = "book")
@Table(name = "book")
public class Book extends BaseEntity {

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "genre", nullable = false)
    private String genre;

    @Column(name = "publicationYear", nullable = false)
    private int publicationYear;

    @Column(name = "isbn", nullable = false)
    private String isbn;

    @ManyToOne(targetEntity = Author.class, optional = false)
    private Author author;

}
