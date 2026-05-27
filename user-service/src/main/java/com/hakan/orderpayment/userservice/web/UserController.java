package com.hakan.orderpayment.userservice.web;

import com.hakan.orderpayment.userservice.dto.UserResponse;
import com.hakan.orderpayment.userservice.service.UserService;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public UserResponse me(Authentication authentication) {
        return userService.getCurrentUser(authentication);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/check")
    public Map<String, Object> adminCheck() {
        return Map.of(
                "status", "ok",
                "message", "Only ADMIN role can access this endpoint"
        );
    }
}
