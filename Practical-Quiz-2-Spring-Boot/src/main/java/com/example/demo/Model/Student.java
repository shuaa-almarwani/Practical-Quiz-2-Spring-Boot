package com.example.demo.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {
    @NotEmpty(message = "ID Should not be empty ")
    @NotBlank(message = "id must not be blank")
    private String ID;
    @NotEmpty(message = "name Should not be empty ")
    @NotBlank(message = "name must not be blank")
    private String name;
    @NotNull(message = "age Should not be empty ")
    @Positive(message = " age should be a valid number ")
    private int age;
    @NotEmpty(message = "Major should not be empty ")
    @NotBlank(message = " major must not be blank")
    private String major;
}
