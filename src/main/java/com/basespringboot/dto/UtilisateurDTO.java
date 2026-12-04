package com.basespringboot.dto;

public record UtilisateurDTO(Long id, String email, String username) {
    // Used to handle objects returned by the API.
    // The password must not be exposed.
}
