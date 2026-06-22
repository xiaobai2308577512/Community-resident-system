package com.community.web.dto;

import jakarta.validation.constraints.NotNull;

public class EnrollRequest {

    @NotNull private Long residentId;

    public Long getResidentId() {
        return residentId;
    }

    public void setResidentId(Long residentId) {
        this.residentId = residentId;
    }
}
