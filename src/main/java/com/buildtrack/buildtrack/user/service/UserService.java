package com.buildtrack.buildtrack.user.service;

import com.buildtrack.buildtrack.common.exception.EmailAlreadyExistsException;
import com.buildtrack.buildtrack.user.dto.CreateAccountRequest;
import com.buildtrack.buildtrack.user.entity.User;
import com.buildtrack.buildtrack.user.enums.Role;
import com.buildtrack.buildtrack.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.buildtrack.buildtrack.user.dto.UpdateProfileRequest;
import com.buildtrack.buildtrack.user.dto.ChangePasswordRequest;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(CreateAccountRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.TEAM_MEMBER);

        userRepository.save(user);
    }

    public User updateProfile(String currentEmail, UpdateProfileRequest request) {

        User user = userRepository.findByEmail(currentEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (userRepository.existsByEmailAndIdNot(request.getEmail(), user.getId())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());

        return userRepository.save(user);
    }


}
