package com.modulo.catastro.session;


import com.modulo.catastro.models.session.UserSessionInfo;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.servlet.http.HttpSession;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class UserSessionContainer implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Map<String, UserSessionInfo> userSessions = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        // Initialize any required resources
    }

    public void addUserSession(String username, Long id, HttpSession session) {
        UserSessionInfo sessionInfo = new UserSessionInfo(username, id, session);
        userSessions.put(username, sessionInfo);
    }

    public void removeUserSession(String username) {
        userSessions.remove(username);
    }

    public UserSessionInfo getUserSession(String username) {
        return userSessions.get(username);
    }

    public UserSessionInfo getUserSessionId(Long id) {
        for (UserSessionInfo sessionInfo : userSessions.values()) {
            if (sessionInfo.getId().equals(id)) {
                return sessionInfo;
            }
        }
        return null;
    }

    public boolean isUserLoggedIn(String username) {
        return userSessions.containsKey(username);
    }

    public Collection<UserSessionInfo> getAllActiveSessions() {
        return userSessions.values();
    }

    public void invalidateUserSession(String username) {
        UserSessionInfo sessionInfo = userSessions.get(username);
        if (sessionInfo != null) {
            System.out.println("Invalidating session for user: " + username);
            HttpSession session = sessionInfo.getSession();
            if (session != null) {
                try {
                    session.invalidate();
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                }
            }
            userSessions.remove(username);
        }
    }

    public void invalidateUserSessionId(Long id) {
        String username = null;
        UserSessionInfo sessionInfo = null;
        for (Map.Entry<String, UserSessionInfo> session : userSessions.entrySet()) {
            if (session.getValue().getId().equals(id)) {
                username = session.getKey();
                sessionInfo = session.getValue();
                break;
            }
        }
        if (sessionInfo != null) {
            System.out.println("Invalidating session for user: " + username + " with id: " + id + " ...");
            HttpSession session = sessionInfo.getSession();
            if (session != null) {
                try {
                    session.invalidate();
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                }
            }
            userSessions.remove(username);
        }
    }
}

