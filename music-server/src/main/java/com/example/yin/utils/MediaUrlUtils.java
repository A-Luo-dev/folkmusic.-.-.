package com.example.yin.utils;

public class MediaUrlUtils {
    private static final String BUCKET_PATH_MARKER = "/user01/";

    private MediaUrlUtils() {
    }

    public static String normalizeMediaUrl(String url) {
        if (url == null || url.isEmpty()) {
            return url;
        }
        int markerIndex = url.indexOf(BUCKET_PATH_MARKER);
        if (markerIndex >= 0) {
            return url.substring(markerIndex + "/user01".length());
        }
        return url;
    }
}
