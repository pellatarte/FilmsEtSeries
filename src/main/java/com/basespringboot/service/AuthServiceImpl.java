package com.basespringboot.service;

import com.basespringboot.dto.LoginDTO;
import com.basespringboot.dto.RegisterDTO;
import com.basespringboot.dto.UtilisateurDTO;
import com.basespringboot.entity.Utilisateur;
import com.basespringboot.repository.UtilisateurRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UtilisateurRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UtilisateurRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UtilisateurDTO inscrire(RegisterDTO dto) {
        String email = dto.email().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Un compte existe déjà avec cet email"
            );
        }

        Utilisateur user = new Utilisateur();
        user.setUsername(dto.username().trim());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(dto.password())); // never stored as plain text
        return versDTO(userRepository.save(user));
    }

    @Override
    @Transactional(readOnly = true)
    public UtilisateurDTO verifierIdentifiants(LoginDTO dto) {
        String email = dto.email().trim().toLowerCase();

        // Use the same message in both cases so we do not reveal whether the email exists
        Utilisateur user = userRepository.findByEmail(email)
                .orElseThrow(this::identifiantsInvalides);

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw identifiantsInvalides();
        }
        return versDTO(user);
    }

    private ResponseStatusException identifiantsInvalides() {
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Identifiants invalides");
    }

    private UtilisateurDTO versDTO(Utilisateur user) {
        return new UtilisateurDTO(user.getIdUtilisateur(), user.getNom(), user.getEmail());
    }
}