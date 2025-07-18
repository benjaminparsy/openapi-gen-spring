package com.benjamin.parsy.ogs.shared;

import com.benjamin.parsy.ogs.shared.exception.TechnicalException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.lang.NonNull;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public abstract class GenericServiceImpl<I> implements GenericService<I> {

    private final JpaRepository<I, Long> repository;

    public I save(I obj) {
        return repository.save(obj);
    }

    public List<I> findAll() {
        return repository.findAll();
    }

    public Optional<I> findById(@NonNull Long id) {
        return repository.findById(id);
    }

    public List<I> findAllByIdIn(@NonNull List<Long> ids) {
        return repository.findAllById(ids);
    }

    public I deleteById(@NonNull long id) throws TechnicalException {

        I item = repository.findById(id).orElseThrow(() ->
                new TechnicalException("Cannot find item at id " + id));

        try {
            repository.deleteById(id);
        } catch (Exception e) {
            throw new TechnicalException("An error occurred when deleting the element with id " + id, e);
        }

        return item;
    }

}
