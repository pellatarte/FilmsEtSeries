package com.basespringboot.dto;
import jakarta.validation.constraints.*;
public record RegisterDTO(@NotBlank @Size(max=100) String username, @NotBlank @Email @Size(max=254) String email, @NotBlank @Size(min=8,max=72) String password) {}
