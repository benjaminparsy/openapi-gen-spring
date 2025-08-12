package com.benjamin.parsy.ogs.utils;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Function;

@Component
public class GenericPageMapper {

    public <T, D> Page<D> mapPage(Page<T> source, Function<T, D> mapper) {

        List<D> mappedContent = source.getContent()
                .stream()
                .map(mapper)
                .toList();

        return new PageImpl<>(mappedContent, source.getPageable(), source.getTotalElements());
    }

}
