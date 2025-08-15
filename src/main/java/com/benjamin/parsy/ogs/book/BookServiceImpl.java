package com.benjamin.parsy.ogs.book;

import com.benjamin.parsy.ogs.shared.service.GenericServiceImpl;
import com.benjamin.parsy.ogs.shared.service.PagePrefetchService;
import com.benjamin.parsy.ogs.shared.utils.CacheKeyUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
@Slf4j
public class BookServiceImpl extends GenericServiceImpl<Book> implements BookService {

    private final BookRepository bookRepository;
    private final PagePrefetchService pagePrefetchService;

    public BookServiceImpl(BookRepository repository, PagePrefetchService pagePrefetchService) {
        super(repository);
        this.bookRepository = repository;
        this.pagePrefetchService = pagePrefetchService;
    }

    @Cacheable(
            value = CacheKeyUtils.BOOK_PAGES_KEY,
            key = "T(com.benjamin.parsy.ogs.shared.utils.CacheKeyUtils).buildPageKey(#pageable.pageNumber, #pageable.pageSize, #pageable.sort)"
    )
    @Override
    public Page<Book> findAll(@NonNull Pageable pageable) {

        log.debug("Finding all books with pageable '{}'", pageable);

        Function<Pageable, Page<Book>> pageFetcher = bookRepository::findAll;
        Page<Book> bookPage = pageFetcher.apply(pageable);

        pagePrefetchService.prefetchAdjacentPages(bookPage.getNumber(), bookPage.getNumberOfElements(), bookPage.getSort(), bookPage.getTotalPages(), CacheKeyUtils.BOOK_PAGES_KEY, pageFetcher);

        return bookPage;
    }

}
