package com.community.web.controller;

import com.community.domain.entity.ConvenienceServiceRequest;
import com.community.domain.entity.ConvenienceServiceRequest.Status;
import com.community.service.ConvenienceServiceAppService;
import com.community.web.dto.ApiResponse;
import java.util.List;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/convenience")
public class ConvenienceController {

    private final ConvenienceServiceAppService service;

    public ConvenienceController(ConvenienceServiceAppService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<ConvenienceServiceRequest>> list() {
        return ApiResponse.ok(service.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<ConvenienceServiceRequest> get(@PathVariable Long id) {
        return ApiResponse.ok(service.get(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN','GRID_WORKER')")
    public ApiResponse<ConvenienceServiceRequest> create(@RequestBody ConvenienceServiceRequest body) {
        body.setId(null);
        return ApiResponse.ok(service.create(body));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<ConvenienceServiceRequest> status(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String raw = body.get("status");
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("缺少 status 字段");
        }
        Status st = Status.valueOf(raw.trim());
        return ApiResponse.ok(service.updateStatus(id, st));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ApiResponse.okMessage("已删除");
    }
}
