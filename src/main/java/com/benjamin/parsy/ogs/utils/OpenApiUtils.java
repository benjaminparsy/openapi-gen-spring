package com.benjamin.parsy.ogs.utils;

import java.util.List;

public final class OpenApiUtils {

    private OpenApiUtils() {
        // Private constructor for utility class
    }

    public static class TagKey {

        public static final String AUTHOR = "Author";
        public static final String BOOK = "Book";

        public static List<String> getTags() {
            return List.of(AUTHOR,
                    BOOK
            );
        }

    }

    public static class ErrorResponseKey {

        public static final String ERROR_400 = "400Response";
        public static final String ERROR_404 = "404Response";
        public static final String ERROR_500 = "500Response";

    }

}
