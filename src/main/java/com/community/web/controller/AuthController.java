package com.community.web.controller;

import com.community.domain.entity.SysUser;
import com.community.security.CommunityUserDetails;
import com.community.security.JwtService;
import com.community.security.SecurityUtils;
import com.community.web.dto.ApiResponse;
import com.community.web.dto.LoginRequest;
import com.community.web.dto.LoginResponse;
import com.community.web.dto.UserSummaryDto;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        String username = request.getUsername() != null ? request.getUsername().trim() : "";
        Authentication auth =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(username, request.getPassword()));
        CommunityUserDetails details = (CommunityUserDetails) auth.getPrincipal();
        SysUser user = details.getUser();
        String token = jwtService.generateToken(user);
        LoginResponse resp = new LoginResponse(token, user.getUsername(), user.getRealName(), user.getRole());
        return ApiResponse.ok(resp);
    }

    @GetMapping("/me")
    public ApiResponse<UserSummaryDto> me() {
        CommunityUserDetails u = SecurityUtils.currentUser();
        SysUser user = u.getUser();
        return ApiResponse.ok(
                new UserSummaryDto(user.getId(), user.getUsername(), user.getRealName(), user.getRole(), user.isEnabled()));
    }
}
