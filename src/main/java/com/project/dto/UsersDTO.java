package com.project.dto;

import com.project.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UsersDTO {
    private Integer id;

    @NotEmpty(message = "{users.name.empty}")
    private String name;

    @NotEmpty(message = "{users.email.empty}")
    @Email(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$", message = "{users.email.invalid}")
    private String email;

    @NotEmpty(message = "{users.password.empty}")
    @Size(min = 8, message = "{user.password.size.invalid}")
    private String password;

    private Role role;
}