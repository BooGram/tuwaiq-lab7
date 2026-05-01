package com.example.tuwaiqlab7.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Exam {
    @NotEmpty(message = "ID is required")
    private String id;
    @NotEmpty(message = "Title cannot be empty")
    private String title;
    @Positive(message = "Marks must be positive")
    private Double totalMarks;
}
