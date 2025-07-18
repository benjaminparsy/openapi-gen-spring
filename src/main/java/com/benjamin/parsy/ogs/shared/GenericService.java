package com.benjamin.parsy.ogs.shared;

import com.benjamin.parsy.ogs.shared.exception.TechnicalException;
import org.springframework.lang.NonNull;

import java.util.List;
import java.util.Optional;

public interface GenericService<I> {

    I save(I obj);

    List<I> findAll();

    Optional<I> findById(@NonNull Long id);

    List<I> findAllByIdIn(@NonNull List<Long> ids);

    I deleteById(@NonNull long id) throws TechnicalException;

}
