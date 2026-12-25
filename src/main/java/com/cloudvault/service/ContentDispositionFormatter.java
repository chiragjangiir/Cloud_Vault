package com.cloudvault.service;

public final class ContentDispositionFormatter {
    private ContentDispositionFormatter() {}

    public static String formatAttachment(String filename) {
        return format("attachment", filename);
    }

    public static String formatInline(String filename) {
        return format("inline", filename);
    }

    private static String format(String dispositionType, String filename) {
        if (filename == null) {
            return dispositionType;
        }
        String stripped = stripControlChars(filename).trim();
        if (stripped.isEmpty()) {
            return dispositionType;
        }
        String sanitized = stripped.replace("\\", "\\\\").replace("\"", "\\\"");
        return dispositionType + "; filename=\"" + sanitized + "\"";
    }

    private static String stripControlChars(String value) {
        StringBuilder sb = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch >= 0x20 && ch != 0x7f) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
