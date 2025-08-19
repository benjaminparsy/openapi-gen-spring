package com.benjamin.parsy.ogs.book;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.lang.NonNull;

public interface BookRepository extends JpaRepository<Book, Long> {

    @NonNull
    @Override
    @EntityGraph(attributePaths = "author")
    Page<Book> findAll(@NonNull Pageable pageable);

}
