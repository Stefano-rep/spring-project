package com.stefano.order_management_api.mapper;

import com.stefano.order_management_api.model.dto.CreateUserRequest;
import com.stefano.order_management_api.model.dto.UpdateUserRequest;
import com.stefano.order_management_api.model.dto.UserResponse;
import com.stefano.order_management_api.model.entity.User;

public class UserMapper {
    public static User toEntity (CreateUserRequest request) {
        return new User(request.getName(), request.getEmail());
    }

    public static User toEntity (UpdateUserRequest request) {
        return new User(request.getName(), request.getEmail());
    }

    public static UserResponse toResponse (User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }
}
