package com.darkun7.guidebook.scheduler;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class BroadcastTest {
    @Test
    void createsAdventureFiveClickEventsFromConfiguredActions() {
        assertNotNull(Broadcast.createClickEvent("run_command", "/guide rules"));
        assertNotNull(Broadcast.createClickEvent("suggest_command", "/guide "));
        assertNotNull(Broadcast.createClickEvent("open_url", "https://example.com"));
    }

    @Test
    void ignoresUnknownClickActions() {
        assertNull(Broadcast.createClickEvent("unknown", "value"));
    }
}
