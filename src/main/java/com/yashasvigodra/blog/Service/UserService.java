package com.yashasvigodra.blog.Service;

import com.yashasvigodra.blog.payloads.UserDto;
import com.yashasvigodra.blog.payloads.UserResponse;

import java.util.List;

public interface UserService {
    UserDto registerNewUser(UserDto user);

    UserDto createUser(UserDto user);
    UserDto updateUser(UserDto user, Integer userId);
    UserDto getUserById(Integer userId);
    UserResponse getAllUsers(Integer PageNumber, Integer PageSize);
    void deleteUder(Integer userId);

}
