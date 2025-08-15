package com.benjamin.parsy.ogs.shared.service;

import com.benjamin.parsy.ogs.shared.exception.TechnicalException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.lang.NonNull;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public abstract class GenericServiceImpl<I> implements GenericService<I> {

    private final JpaRepository<I, Long> repository;

    @Override
    public I save(I obj) {
        return repository.save(obj);
    }

    @Override
    public List<I> findAll() {
        return repository.findAll();
    }

    @Override
    public Page<I> findAll(@NonNull Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public Optional<I> findById(@NonNull Long id) {
        return repository.findById(id);
    }

    @Override
    public List<I> findAllByIdIn(@NonNull List<Long> ids) {
        return repository.findAllById(ids);
    }

    @Override
    public I deleteById(long id) throws TechnicalException {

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
