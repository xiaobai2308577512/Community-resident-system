package com.community.web.controller;

import com.community.domain.entity.EpidemicRegistration;
import com.community.security.SecurityUtils;
import com.community.service.EpidemicService;
import com.community.web.dto.ApiResponse;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/epidemic")
public class EpidemicController {

    private final EpidemicService epidemicService;

    public EpidemicController(EpidemicService epidemicService) {
        this.epidemicService = epidemicService;
    }

    @GetMapping
    public ApiResponse<List<EpidemicRegistration>> list() {
        return ApiResponse.ok(epidemicService.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<EpidemicRegistration> get(@PathVariable Long id) {
        return ApiResponse.ok(epidemicService.get(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN','GRID_WORKER')")
    public ApiResponse<EpidemicRegistration> create(@RequestBody EpidemicRegistration body) {
        body.setId(null);
        return ApiResponse.ok(epidemicService.create(body, SecurityUtils.currentUserId()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        epidemicService.delete(id);
        return ApiResponse.okMessage("已删除");
    }
}
