package com.cloudvault.service;

public final class ByteRangeParser {
    public record ByteRange(long start, long end) {}

    private ByteRangeParser() {}

    public static ByteRange parse(String headerValue, long totalLength) {
        if (totalLength <= 0) {
            return new ByteRange(0, -1);
        }
        if (headerValue == null || !headerValue.startsWith("bytes=")) {
            return new ByteRange(0, totalLength - 1);
        }
        String rangePart = headerValue.substring(6).trim();
        String[] parts = rangePart.split("-", -1);
        if (parts.length < 2) {
            return new ByteRange(0, totalLength - 1);
        }
        try {
            if (parts[0].isBlank()) {
                long suffixLength = parts[1].isBlank() ? 0 : Long.parseLong(parts[1].trim());
                if (suffixLength <= 0) {
                    return new ByteRange(0, totalLength - 1);
                }
                long start = Math.max(0, totalLength - suffixLength);
                return new ByteRange(start, totalLength - 1);
            }
            long start = Long.parseLong(parts[0].trim());
            long end = !parts[1].isBlank() ? Long.parseLong(parts[1].trim()) : totalLength - 1;
            start = Math.max(0, Math.min(start, totalLength - 1));
            end = Math.max(start, Math.min(end, totalLength - 1));
            return new ByteRange(start, end);
        } catch (NumberFormatException ex) {
            return new ByteRange(0, totalLength - 1);
        }
    }
}
