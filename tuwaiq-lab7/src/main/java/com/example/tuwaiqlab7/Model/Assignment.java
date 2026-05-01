package com.example.tuwaiqlab7.Model;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor

public class Assignment {
    @NotEmpty(message = "ID is required")
    private String id;
    @NotEmpty(message = "Name cannot be empty")
    private String name;
    @FutureOrPresent(message = "Deadline cannot be in the past")
    private LocalDate deadline;
}
