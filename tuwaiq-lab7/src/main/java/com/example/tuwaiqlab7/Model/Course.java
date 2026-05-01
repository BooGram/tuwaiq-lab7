package com.example.tuwaiqlab7.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {
    @NotEmpty(message = "ID is required")
    private String id;

    @NotEmpty(message = "Name cannot be empty")
    private String name;

    @NotNull(message = "Hours are required")
    @Positive(message = "Hours must be a positive number")
    private int hours;
}
