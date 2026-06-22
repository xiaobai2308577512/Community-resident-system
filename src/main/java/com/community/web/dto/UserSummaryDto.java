package com.community.web.dto;

import com.community.domain.entity.UserRole;

public class UserSummaryDto {

    private Long id;
    private String username;
    private String realName;
    private UserRole role;
    private boolean enabled;

    public UserSummaryDto() {}

    public UserSummaryDto(Long id, String username, String realName, UserRole role, boolean enabled) {
        this.id = id;
        this.username = username;
        this.realName = realName;
        this.role = role;
        this.enabled = enabled;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
