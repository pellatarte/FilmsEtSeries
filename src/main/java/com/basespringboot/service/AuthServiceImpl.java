package com.basespringboot.service;

import com.basespringboot.dto.LoginDTO;
import com.basespringboot.dto.RegisterDTO;
import com.basespringboot.dto.UtilisateurDTO;
import com.basespringboot.entity.Utilisateur;
import com.basespringboot.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UtilisateurDTO inscrire(RegisterDTO dto) {
        String email = dto.email().trim().toLowerCase();

        if (utilisateurRepository.findByEmail(email).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Un compte existe déjà avec cet email"
            );
        }

        Utilisateur user = new Utilisateur();
        user.setUsername(dto.username().trim());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(dto.password())); // never stored as plain text
        return versDTO(utilisateurRepository.save(user), email);
    }

    @Override
    @Transactional(readOnly = true)
    public UtilisateurDTO verifierIdentifiants(LoginDTO dto) {
        String email = dto.email().trim().toLowerCase();

        // Use the same message in both cases so we do not reveal whether the email exists
        Utilisateur user = utilisateurRepository.findByEmail(email)
                .orElseThrow(this::identifiantsInvalides);

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw identifiantsInvalides();
        }
        return versDTO(user, email);
    }

    private ResponseStatusException identifiantsInvalides() {
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Identifiants invalides");
    }

    private UtilisateurDTO versDTO(Utilisateur user, String email) {
        return new UtilisateurDTO(user.getId(), user.getUsername(), email);
    }
}