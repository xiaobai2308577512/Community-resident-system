package com.community.web.controller;

import com.community.domain.entity.SysUser;
import com.community.service.UserAdminService;
import com.community.web.dto.ApiResponse;
import com.community.web.dto.CreateUserRequest;
import com.community.web.dto.UserSummaryDto;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/users")
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class AdminUserController {

    private final UserAdminService userAdminService;

    public AdminUserController(UserAdminService userAdminService) {
        this.userAdminService = userAdminService;
    }

    @GetMapping
    public ApiResponse<List<UserSummaryDto>> list() {
        return ApiResponse.ok(
                userAdminService.listUsers().stream()
                        .map(u -> new UserSummaryDto(u.getId(), u.getUsername(), u.getRealName(), u.getRole(), u.isEnabled()))
                        .toList());
    }

    @PostMapping
    public ApiResponse<UserSummaryDto> create(@Valid @RequestBody CreateUserRequest req) {
        SysUser u = userAdminService.create(req);
        return ApiResponse.ok(
                new UserSummaryDto(u.getId(), u.getUsername(), u.getRealName(), u.getRole(), u.isEnabled()));
    }

    @PostMapping("/{id}/disable")
    public ApiResponse<Void> disable(@PathVariable Long id) {
        userAdminService.disableUser(id);
        return ApiResponse.okMessage("已禁用");
    }

    @PostMapping("/{id}/enable")
    public ApiResponse<Void> enable(@PathVariable Long id) {
        userAdminService.enableUser(id);
        return ApiResponse.okMessage("已启用");
    }
}
