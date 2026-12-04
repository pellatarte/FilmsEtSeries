package com.basespringboot.service;

import com.basespringboot.dto.LoginDTO;
import com.basespringboot.dto.RegisterDTO;
import com.basespringboot.dto.UtilisateurDTO;

public interface AuthService {

    /** Registers a user: hashes the password (BCrypt), then saves the user to the database. */
    UtilisateurDTO inscrire(RegisterDTO dto);

    /** Verifies the credentials. Returns 401 if they are invalid. */
    UtilisateurDTO verifierIdentifiants(LoginDTO dto);
}