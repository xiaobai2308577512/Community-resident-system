package com.community.web.dto;

import com.community.domain.entity.UserRole;

public class LoginResponse {

    private String token;
    private String username;
    private String realName;
    private UserRole role;

    public LoginResponse() {}

    public LoginResponse(String token, String username, String realName, UserRole role) {
        this.token = token;
        this.username = username;
        this.realName = realName;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
