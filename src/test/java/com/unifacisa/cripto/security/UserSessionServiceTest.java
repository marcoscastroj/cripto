package com.unifacisa.cripto.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserSessionServiceTest {

    private UserSessionService sessionService;

    @BeforeEach
    void setUp() {
        sessionService = new UserSessionService();
    }

    @Test
    void testInitialState() {
        assertFalse(sessionService.isLogged());
        assertNull(sessionService.getLoggedUser());
    }

    @Test
    void testLogin() {
        sessionService.login("teste");

        assertTrue(sessionService.isLogged());
        assertEquals("teste", sessionService.getLoggedUser());
    }

    @Test
    void testLogout() {
        sessionService.login("teste");
        sessionService.logout();

        assertFalse(sessionService.isLogged());
        assertNull(sessionService.getLoggedUser());
    }

    @Test
    void testOverrideLogin() {
        sessionService.login("user1");
        sessionService.login("user2");

        assertTrue(sessionService.isLogged());
        assertEquals("user2", sessionService.getLoggedUser());
    }
}
