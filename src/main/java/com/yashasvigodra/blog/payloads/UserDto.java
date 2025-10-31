package com.yashasvigodra.blog.payloads;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@Getter
@Setter
@Data
public class UserDto {

    private int id;

    @NotEmpty
    @Size(min = 3,message = "name must contain atleat 3 characters")
    private String name;

    @Email(message = "Email address is not valid")
    private String email;

    @NotEmpty
    @Size(min = 3, max = 10, message ="password must be between 3 to 10 characters")
    private String password;

    @NotEmpty
    private String about;

    private Set<RoleDto>roles = new HashSet<>();
}
