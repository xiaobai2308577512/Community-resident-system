package com.community.web.controller;

import com.community.domain.entity.House;
import com.community.service.HouseService;
import com.community.web.dto.ApiResponse;
import java.util.List;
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
@RequestMapping("/api/houses")
public class HouseController {

    private final HouseService houseService;

    public HouseController(HouseService houseService) {
        this.houseService = houseService;
    }

    @GetMapping
    public ApiResponse<List<House>> list() {
        return ApiResponse.ok(houseService.listAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<House> get(@PathVariable Long id) {
        return ApiResponse.ok(houseService.get(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<House> create(@RequestBody House house) {
        house.setId(null);
        return ApiResponse.ok(houseService.save(house));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<House> update(@PathVariable Long id, @RequestBody House patch) {
        return ApiResponse.ok(houseService.update(id, patch));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        houseService.delete(id);
        return ApiResponse.okMessage("已删除");
    }
}
