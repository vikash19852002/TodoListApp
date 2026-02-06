package com.sf.todo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterRequest {

    @NotNull(message = "Username is required")
    @Size(min = 8, max = 12, message = "Username must be between 8 and 12 characters long")
    private String userName;

    @NotNull(message = "Password is required")
    @Size(min = 8, message = "Password must be minimum 8 characters long")
    private String password;

    @NotNull(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
}
