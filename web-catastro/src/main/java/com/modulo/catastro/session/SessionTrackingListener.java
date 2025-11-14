package com.modulo.catastro.session;


import jakarta.inject.Inject;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class SessionTrackingListener implements HttpSessionListener {

    @Inject
    private UserSessionContainer sessionContainer;

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        String username = (String) session.getAttribute("username");
        System.out.println("Session created for user: " + username + " with id: " + session.getId() + " session activas " + sessionContainer.getAllActiveSessions().size());

    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        String username = (String) session.getAttribute("username");
        if (username != null) {
            sessionContainer.removeUserSession(username);
        }
    }
}

