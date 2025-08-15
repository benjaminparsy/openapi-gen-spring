package com.benjamin.parsy.ogs.author;

import com.benjamin.parsy.ogs.shared.service.GenericServiceImpl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthorServiceImpl extends GenericServiceImpl<Author> implements AuthorService {

    public AuthorServiceImpl(JpaRepository<Author, Long> repository) {
        super(repository);
    }

}
