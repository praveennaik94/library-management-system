package com.library.management.mapper;

import com.library.management.dto.UserResponse;
import com.library.management.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {

        return new UserResponse(

                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()

        );
    }
}