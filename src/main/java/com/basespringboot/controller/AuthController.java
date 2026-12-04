package com.basespringboot.controller;
import com.basespringboot.dto.*;
import com.basespringboot.service.AuthService;
import jakarta.servlet.http.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.csrf.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService service;
    private final SecurityContextRepository contexts;
    private final CookieCsrfTokenRepository csrf;
    public AuthController(AuthService service, SecurityContextRepository contexts, CookieCsrfTokenRepository csrf) {
        this.service=service; this.contexts=contexts; this.csrf=csrf;
    }
    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token) { return token; }
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UtilisateurDTO register(@Valid @RequestBody RegisterDTO dto) { return service.inscrire(dto); }
    @PostMapping("/login")
    public UtilisateurDTO login(@Valid @RequestBody LoginDTO dto, HttpServletRequest request, HttpServletResponse response) {
        UtilisateurDTO user=service.verifierIdentifiants(dto);
        request.getSession(true); request.changeSessionId();
        var context=SecurityContextHolder.createEmptyContext();
        context.setAuthentication(UsernamePasswordAuthenticationToken.authenticated(user.email(), null, List.of(new SimpleGrantedAuthority("ROLE_"+user.role()))));
        SecurityContextHolder.setContext(context);
        contexts.saveContext(context,request,response);
        request.getSession().setAttribute("utilisateur",user);
        csrf.saveToken(null,request,response);
        return user;
    }
    @GetMapping("/me")
    public UtilisateurDTO me(HttpServletRequest request) {
        var session=request.getSession(false);
        if(session==null || !(session.getAttribute("utilisateur") instanceof UtilisateurDTO user)) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        return user;
    }
}
