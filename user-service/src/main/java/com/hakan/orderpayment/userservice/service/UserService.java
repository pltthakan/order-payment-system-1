package com.hakan.orderpayment.userservice.service;

import com.hakan.orderpayment.userservice.domain.AppUser;
import com.hakan.orderpayment.userservice.dto.UserResponse;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public UserResponse getCurrentUser(Authentication authentication) {
        AppUser user = (AppUser) authentication.getPrincipal();
        return UserResponse.from(user);
    }
}
