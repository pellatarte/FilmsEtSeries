package com.basespringboot.dto;

public record UtilisateurDTO(Long id, String email, String username) {
    // Permet de manipuler les objets renvoyés par l'API: 
    // ON ne doit pas voir le password
}
