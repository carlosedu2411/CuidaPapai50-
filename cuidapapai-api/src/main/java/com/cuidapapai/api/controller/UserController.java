package com.cuidapapai.api.controller;

import com.cuidapapai.api.config.UserResolver;
import com.cuidapapai.api.dto.UpdateProfileHealthRequest;
import com.cuidapapai.api.dto.UserProfileResponse;
import com.cuidapapai.api.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserResolver userResolver;

    @GetMapping("/api/v1/users/me")
    public ResponseEntity<UserProfileResponse> getCurrentUser(
            HttpServletRequest request,
            @RequestParam(name = "user_id", required = false) String userId
    ) {
        String resolvedUserId = userResolver.resolveUserId(request, userId);
        return ResponseEntity.ok(userService.getCurrentUser(resolvedUserId));
    }

    @GetMapping("/api/v1/profile")
    public ResponseEntity<UserProfileResponse> getProfile(HttpServletRequest request) {
        String userId = userResolver.resolveAuthenticatedUserId(request);
        return ResponseEntity.ok(userService.getCurrentUser(userId));
    }

    @PutMapping("/api/v1/profile/health")
    public ResponseEntity<UserProfileResponse> updateHealthProfile(
            HttpServletRequest request,
            @Valid @RequestBody UpdateProfileHealthRequest body
    ) {
        String userId = userResolver.resolveAuthenticatedUserId(request);
        return ResponseEntity.ok(userService.updateHealthProfile(userId, body));
    }
}
