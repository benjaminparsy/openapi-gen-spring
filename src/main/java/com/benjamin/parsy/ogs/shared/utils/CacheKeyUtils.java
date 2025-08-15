package com.benjamin.parsy.ogs.shared.utils;

import org.springframework.data.domain.Sort;

public final class CacheKeyUtils {

    public static final String BOOK_PAGES_KEY = "book-pages";

    private CacheKeyUtils() {
        // Private constructor for utility class
    }

    public static String buildPageKey(int page, int size, Sort sort) {
        return page + "_" + size + "_" + sort.toString();
    }

}
