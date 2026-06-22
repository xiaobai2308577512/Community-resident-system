package com.community.web.controller;

import com.community.domain.entity.Resident;
import com.community.service.ResidentService;
import com.community.web.dto.ApiResponse;
import com.community.web.dto.PagedResult;
import com.community.web.dto.ResidentQueryParams;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/residents")
public class ResidentController {

    private final ResidentService residentService;

    public ResidentController(ResidentService residentService) {
        this.residentService = residentService;
    }

    @GetMapping
    public ApiResponse<PagedResult<Resident>> search(
            @ModelAttribute ResidentQueryParams params,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.ok(residentService.search(params, page, size));
    }

    @GetMapping("/{id}")
    public ApiResponse<Resident> get(@PathVariable Long id) {
        return ApiResponse.ok(residentService.get(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN','GRID_WORKER')")
    public ApiResponse<Resident> create(@RequestBody Resident resident) {
        resident.setId(null);
        return ApiResponse.ok(residentService.create(resident));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN','GRID_WORKER')")
    public ApiResponse<Resident> update(@PathVariable Long id, @RequestBody Resident patch) {
        patch.setId(null);
        return ApiResponse.ok(residentService.update(id, patch));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        residentService.delete(id);
        return ApiResponse.okMessage("已删除");
    }

    @GetMapping("/export")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN','GRID_WORKER')")
    public ResponseEntity<byte[]> export(@ModelAttribute ResidentQueryParams params) {
        byte[] csv = residentService.exportCsv(params);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"residents.csv\"")
                .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                .body(csv);
    }
}
