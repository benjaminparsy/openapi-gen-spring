package com.benjamin.parsy.ogs.book;

import com.benjamin.parsy.ogs.shared.GenericServiceImpl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl extends GenericServiceImpl<Book> implements BookService {

    public BookServiceImpl(JpaRepository<Book, Long> repository) {
        super(repository);
    }

}
