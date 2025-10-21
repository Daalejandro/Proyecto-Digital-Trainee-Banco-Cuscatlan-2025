package org.bancocuscatlanproyecto.intraestructura.rest;

import lombok.extern.slf4j.Slf4j;
import org.bancocuscatlanproyecto.intraestructura.dto.UserDTO;
import org.bancocuscatlanproyecto.intraestructura.jwt.JWTGenerator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/api/v1/security")
@RestController
public class loginController {

    private final AuthenticationManager authenticationManager; // LLamamos al Bean Auth

    private final JWTGenerator jwtGenerator;

    public loginController(AuthenticationManager authenticationManager, JWTGenerator jwtGenerator) {
        this.authenticationManager = authenticationManager;
        this.jwtGenerator = jwtGenerator;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserDTO user) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.email(), user.contrasenia())
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);

            log.info("Rol del usuario autenticado: " + SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().findFirst().get().toString());

            String token = jwtGenerator.getToken(user.email());
            return new ResponseEntity("Usuario logueado correctamente: " + token, HttpStatus.OK);

        }catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Credenciales incorrectas, verifique el correo o contraseña");
        }
    }

}
