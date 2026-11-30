package com.buildtrack.buildtrack.user.dto;


import com.buildtrack.buildtrack.user.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CurrentUserResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Role role;
}
