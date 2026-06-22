package com.community.service;

import com.community.domain.entity.SysUser;
import com.community.domain.entity.UserRole;
import com.community.domain.repository.SysUserRepository;
import com.community.web.dto.CreateUserRequest;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserAdminService {

    private final SysUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserAdminService(SysUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<SysUser> listUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public SysUser create(CreateUserRequest req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new IllegalArgumentException("用户名已存在");
        }
        if (req.getRole() == UserRole.SUPER_ADMIN) {
            throw new IllegalArgumentException("不能通过接口创建超级管理员");
        }
        SysUser u = new SysUser();
        u.setUsername(req.getUsername().trim());
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        u.setRealName(req.getRealName());
        u.setRole(req.getRole());
        u.setEnabled(true);
        return userRepository.save(u);
    }

    @Transactional
    public void disableUser(Long id) {
        SysUser u = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("用户不存在"));
        if (u.getRole() == UserRole.SUPER_ADMIN) {
            throw new IllegalArgumentException("不能禁用超级管理员");
        }
        u.setEnabled(false);
        userRepository.save(u);
    }

    @Transactional
    public void enableUser(Long id) {
        SysUser u = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("用户不存在"));
        if (u.getRole() == UserRole.SUPER_ADMIN) {
            throw new IllegalArgumentException("不能操作超级管理员");
        }
        u.setEnabled(true);
        userRepository.save(u);
    }
}
