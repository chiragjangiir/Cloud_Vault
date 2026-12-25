package com.cloudvault.unit;

import com.cloudvault.service.ContentDispositionFormatter;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContentDispositionFormatterTest {
    @Test
    void testFormat() {
        assertEquals("attachment; filename=\"report.pdf\"", ContentDispositionFormatter.formatAttachment("report.pdf"));
        assertEquals("inline; filename=\"image.png\"", ContentDispositionFormatter.formatInline("image.png"));
        assertEquals("attachment", ContentDispositionFormatter.formatAttachment(""));
        assertEquals("inline", ContentDispositionFormatter.formatInline(null));
    }

    @Test
    void testStripsControlCharactersAndEscapesBackslashes() {
        String injected = "report\r\nX-Injected: evil\\path\"name.pdf";
        assertEquals(
                "attachment; filename=\"reportX-Injected: evil\\\\path\\\"name.pdf\"",
                ContentDispositionFormatter.formatAttachment(injected)
        );
    }
}
