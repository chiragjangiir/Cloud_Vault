package com.cloudvault.unit;

import com.cloudvault.service.ByteRangeParser;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ByteRangeParserTest {
    @Test
    void testByteRangeParsing() {
        ByteRangeParser.ByteRange range = ByteRangeParser.parse("bytes=0-499", 1000);
        assertEquals(0, range.start());
        assertEquals(499, range.end());

        ByteRangeParser.ByteRange rangeSuffix = ByteRangeParser.parse("bytes=500-", 1000);
        assertEquals(500, rangeSuffix.start());
        assertEquals(999, rangeSuffix.end());

        ByteRangeParser.ByteRange tailRange = ByteRangeParser.parse("bytes=-200", 1000);
        assertEquals(800, tailRange.start());
        assertEquals(999, tailRange.end());

        ByteRangeParser.ByteRange oversizedTail = ByteRangeParser.parse("bytes=-5000", 1000);
        assertEquals(0, oversizedTail.start());
        assertEquals(999, oversizedTail.end());

        ByteRangeParser.ByteRange malformed = ByteRangeParser.parse("bytes=abc-def", 1000);
        assertEquals(0, malformed.start());
        assertEquals(999, malformed.end());
    }
}
