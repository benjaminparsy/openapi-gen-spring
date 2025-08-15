package com.benjamin.parsy.ogs.shared.service;

import com.benjamin.parsy.ogs.shared.exception.TechnicalException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;

import java.util.List;
import java.util.Optional;

public interface GenericService<I> {

    I save(I obj);

    List<I> findAll();

    Page<I> findAll(Pageable pageable);

    Optional<I> findById(@NonNull Long id);

    List<I> findAllByIdIn(@NonNull List<Long> ids);

    I deleteById(long id) throws TechnicalException;

}
