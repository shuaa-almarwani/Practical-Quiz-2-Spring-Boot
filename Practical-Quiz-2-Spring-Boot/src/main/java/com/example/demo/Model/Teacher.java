package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Teacher {
    @NotEmpty(message = "ID Should not be empty ")
    @NotBlank(message = "id must not be blank")
    private String ID;
    @NotEmpty(message = "name Should not be empty ")
    @NotBlank(message = "name must not be blank")
    private String name;
    @NotNull(message = "salary Should not be empty ")
    @Positive(message = "salary Should be a valid number ")
    private double salary;
}
