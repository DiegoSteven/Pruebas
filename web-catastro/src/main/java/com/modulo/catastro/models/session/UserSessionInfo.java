package com.modulo.catastro.models.session;

import jakarta.servlet.http.HttpSession;

import java.io.Serializable;
import java.util.Date;

public class UserSessionInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String username;
    private final Long id;
    private final HttpSession session;
    private final Date loginTime;
    private Date lastAccessTime;
    private String ipAddress;
    private String userAgent;

    public UserSessionInfo(String username, Long id, HttpSession session) {
        this.username = username;
        this.id = id;
        this.session = session;
        this.loginTime = new Date();
        this.lastAccessTime = new Date();
    }

    public void updateLastAccessTime() {
        this.lastAccessTime = new Date();
    }

    public Long getId() {
        return id;
    }

    public void setLastAccessTime(Date lastAccessTime) {
        this.lastAccessTime = lastAccessTime;
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public HttpSession getSession() {
        return session;
    }

    public Date getLoginTime() {
        return loginTime;
    }

    public Date getLastAccessTime() {
        return lastAccessTime;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getUserAgent() {
        return userAgent;
    }

    // Setters
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
}

