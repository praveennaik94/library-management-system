package com.library.management.dto;

import com.library.management.enums.Role;

public record UserResponse(

        Long id,
        String name,
        String email,
        Role role

) {
}