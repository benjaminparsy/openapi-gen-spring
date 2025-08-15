package com.benjamin.parsy.ogs.book;

import com.benjamin.parsy.ogs.author.Author;
import com.benjamin.parsy.ogs.shared.service.BaseEntity;
import jakarta.persistence.*;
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

    @Column(name = "publication_year", nullable = false)
    private int publicationYear;

    @Column(name = "isbn", nullable = false)
    private String isbn;

    @JoinColumn(name = "author_id", nullable = false)
    @ManyToOne(optional = false)
    private Author author;

}
