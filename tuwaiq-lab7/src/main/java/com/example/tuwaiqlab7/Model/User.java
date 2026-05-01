package com.example.tuwaiqlab7.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {
    @NotEmpty(message = "ID is required")
    private String id;

    @NotEmpty(message = "Username is required")
    private String username;

    @NotEmpty(message = "Role is required")
    @Pattern(regexp = "admin|instructor|student",message = " only this roles: admin|instructor|student")
    private String role;
}
