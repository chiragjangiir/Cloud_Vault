package com.cloudvault.unit;

import com.cloudvault.service.SignedQueryParamExtractor;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class SignedQueryParamExtractorTest {
    @Test
    void testExtractor() {
        Map<String, String> all = Map.of("X-Amz-Algorithm", "AWS4-HMAC-SHA256", "version", "1");
        Map<String, String> amz = SignedQueryParamExtractor.extractAmzParams(all);
        assertEquals(1, amz.size());
        assertTrue(amz.containsKey("X-Amz-Algorithm"));
        assertTrue(SignedQueryParamExtractor.extractAmzParams(null).isEmpty());
    }

    @Test
    void testHandlesNullKeysAndSortsDeterministically() {
        Map<String, String> input = new java.util.HashMap<>();
        input.put(null, "ignored");
        input.put("X-Amz-Signature", "sig");
        input.put("x-amz-date", "20261225T000000Z");
        Map<String, String> extracted = SignedQueryParamExtractor.extractAmzParams(input);
        assertEquals(java.util.List.of("X-Amz-Signature", "x-amz-date"), java.util.List.copyOf(extracted.keySet()));
    }
}
