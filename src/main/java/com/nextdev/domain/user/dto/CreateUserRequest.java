package com.nextdev.domain.user.dto;

import com.nextdev.domain.user.entity.UserRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateUserRequest {
    private String email;

    private String name;

    private String password;

    private UserRole role;
}
