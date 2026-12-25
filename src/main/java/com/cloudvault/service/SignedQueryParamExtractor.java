package com.cloudvault.service;

import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public final class SignedQueryParamExtractor {
    private SignedQueryParamExtractor() {}

    public static Map<String, String> extractAmzParams(Map<String, String> allParams) {
        Map<String, String> filtered = new TreeMap<>();
        if (allParams == null) return filtered;
        for (Map.Entry<String, String> entry : allParams.entrySet()) {
            String key = entry.getKey();
            if (key != null && key.toLowerCase(Locale.ROOT).startsWith("x-amz-")) {
                filtered.put(key, entry.getValue());
            }
        }
        return filtered;
    }
}
