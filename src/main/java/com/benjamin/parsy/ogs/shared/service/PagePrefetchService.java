package com.benjamin.parsy.ogs.shared.service;

import com.benjamin.parsy.ogs.shared.utils.CacheKeyUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
@RequiredArgsConstructor
@Slf4j
public class PagePrefetchService {

    private final CacheManager cacheManager;

    @Async
    public <T> void prefetchAdjacentPages(int currentPage, int size, Sort sort, int totalPages, String cacheName, Function<Pageable, Page<T>> pageFetcher) {

        if (currentPage > totalPages) {
            log.warn("The requested page {} exceeds the total number of pages for the cache {}.", currentPage, cacheName);
            return;
        }

        // Prefetch next page
        if (currentPage + 1 < totalPages) {
            prefetchPage(currentPage + 1, size, sort, cacheName, pageFetcher);
        }

        // Prefetch previous page
        if (currentPage > 0) {
            prefetchPage(currentPage - 1, size, sort, cacheName, pageFetcher);
        }

        // Prefetch more aggressively if we are at the beginning
        if (currentPage == 0 && totalPages > 2) {
            prefetchPage(2, size, sort, cacheName, pageFetcher);
        }

    }

    private <T> void prefetchPage(int page, int size, Sort sort, String cacheName, Function<Pageable, Page<T>> pageFetcher) {

        String cacheKey = CacheKeyUtils.buildPageKey(page, size, sort);

        Cache cache = cacheManager.getCache(cacheName);
        if (cache != null && cache.get(cacheKey) != null) {
            log.debug("Page '{}' already cached for cache '{}'", cacheKey, cacheName);
            return;
        }

        try {
            log.debug("Prefetching page '{}' for cache '{}'", cacheKey, cacheName);

            Pageable pageable = PageRequest.of(page, size, sort);
            Page<T> bookPage = pageFetcher.apply(pageable);

            if (cache != null) {
                cache.put(cacheKey, bookPage);
                log.debug("Prefetched page '{}' cached for cache '{}'", cacheKey, cacheName);
            }

        } catch (Exception e) {
            log.warn("Error while prefetching page ‘{}’ for cache '{}'", cacheKey, cacheName, e);
        }
    }

}
