package com.benjamin.parsy.ogs.utils;

import java.util.List;

public final class TagUtils {

    public static final String AUTHOR = "Author";
    public static final String BOOK = "Book";

    private TagUtils() {
        // Private constructor for utility class
    }

    public static List<String> getTags() {
        return List.of(AUTHOR,
                BOOK
        );
    }

}
