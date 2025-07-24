package com.benjamin.parsy.ogs.utils;

public final class HttpUtils {

    private HttpUtils() {
        // Private constructor for utility class
    }

    public static final class Status {

        public static final String OK = "200";
        public static final String BAD_REQUEST = "400";
        public static final String NOT_FOUND = "404";
        public static final String INTERNAL_SERVER_ERROR = "500";

        private Status() {
            // Private constructor for utility class
        }

    }

    public static final class Description {

        public static final String OK = "OK";
        public static final String BAD_REQUEST = "Bad request";
        public static final String NOT_FOUND = "Not found";
        public static final String INTERNAL_SERVER_ERROR = "Internal server error";

        private Description() {
            // Private constructor for utility class
        }

    }

}
