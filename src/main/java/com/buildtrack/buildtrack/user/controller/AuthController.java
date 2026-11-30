package com.buildtrack.buildtrack.user.controller;

import com.buildtrack.buildtrack.common.response.ApiResponse;
import com.buildtrack.buildtrack.user.dto.ChangePasswordRequest;
import com.buildtrack.buildtrack.user.dto.CreateAccountRequest;
import com.buildtrack.buildtrack.user.dto.CurrentUserResponse;
import com.buildtrack.buildtrack.user.dto.LoginRequest;
import com.buildtrack.buildtrack.user.dto.UpdateProfileRequest;
import com.buildtrack.buildtrack.user.entity.User;
import com.buildtrack.buildtrack.user.service.AuthService;
import com.buildtrack.buildtrack.user.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    // Register
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Void>> register(
            @Valid @RequestBody CreateAccountRequest request) {

        userService.register(request);

        ApiResponse<Void> response = new ApiResponse<>(
                true,
                "Account created successfully",
                null
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    // Login
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Void>> login(
            @Valid @RequestBody LoginRequest request,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse) {

        authService.login(request, httpRequest, httpResponse);

        ApiResponse<Void> response = new ApiResponse<>(
                true,
                "Login successful",
                null
        );

        return ResponseEntity.ok(response);
    }

    // Get Current User
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<CurrentUserResponse>> getCurrentUser() {

        User user = authService.getCurrentUser();

        CurrentUserResponse currentUser = new CurrentUserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole()
        );

        ApiResponse<CurrentUserResponse> response = new ApiResponse<>(
                true,
                "User retrieved successfully",
                currentUser
        );

        return ResponseEntity.ok(response);
    }

    //UpdateProfile
    @PutMapping("/profile")
    public ResponseEntity<ApiResponse<CurrentUserResponse>> updateProfile(
            @Valid @RequestBody UpdateProfileRequest request,
            Authentication authentication) {

        User updatedUser = userService.updateProfile(
                authentication.getName(),
                request
        );

        CurrentUserResponse data = new CurrentUserResponse(
                updatedUser.getId(),
                updatedUser.getFirstName(),
                updatedUser.getLastName(),
                updatedUser.getEmail(),
                updatedUser.getRole()
        );

        ApiResponse<CurrentUserResponse> response = new ApiResponse<>(
                true,
                "Profile updated successfully",
                data
        );

        return ResponseEntity.ok(response);
    }
//changePassword
@PatchMapping("/change-password")
public ResponseEntity<ApiResponse<Void>> changePassword(
        @Valid @RequestBody ChangePasswordRequest request,
        Authentication authentication,
        HttpServletRequest httpRequest) {

    authService.changePassword(authentication.getName(), request);

    // Invalidate current session
    var session = httpRequest.getSession(false);

    if (session != null) {
        session.invalidate();
    }

    SecurityContextHolder.clearContext();

    return ResponseEntity.ok(
            new ApiResponse<>(true, "Password changed successfully. Please login again.", null)
    );
}
}