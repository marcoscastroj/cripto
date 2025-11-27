package com.unifacisa.cripto.security;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

@Service
@SessionScope
public class UserSessionService {

    private String loggedUser = null;

    public void login(String username) {
        this.loggedUser = username;
    }

    public String getLoggedUser() {
        return loggedUser;
    }

    public void logout() {
        this.loggedUser = null;
    }

    public boolean isLogged() {
        return loggedUser != null;
    }
}
