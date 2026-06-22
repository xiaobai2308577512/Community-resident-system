package com.community.security;

import com.community.domain.repository.SysUserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CommunityUserDetailsService implements UserDetailsService {

    private final SysUserRepository userRepository;

    public CommunityUserDetailsService(SysUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository
                .findByUsername(username)
                .map(CommunityUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("用户不存在"));
    }
}
