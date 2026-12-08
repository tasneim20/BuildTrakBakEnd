package com.buildtrack.buildtrakbakend.user.dto;

import com.buildtrack.buildtrakbakend.user.enums.Role;

public class CurrentUserResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Role role;

    public Long getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public Role getRole() {
        return this.role;
    }

    public CurrentUserResponse(
            Long id,
            String firstName,
            String lastName,
            String email,
            Role role) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.role = role;
    }
}
