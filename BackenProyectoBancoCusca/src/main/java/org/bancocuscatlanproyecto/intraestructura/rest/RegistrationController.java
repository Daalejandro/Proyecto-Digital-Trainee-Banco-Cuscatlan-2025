package org.bancocuscatlanproyecto.intraestructura.rest;

import lombok.extern.slf4j.Slf4j;
import org.bancocuscatlanproyecto.aplication.RegistrationService;
import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/security")
@Slf4j
public class RegistrationController {

    private final BCryptPasswordEncoder passwordEncoder;
    private final RegistrationService registrationService;

    public RegistrationController(BCryptPasswordEncoder passwordEncoder, RegistrationService registrationService) {
        this.passwordEncoder = passwordEncoder;
        this.registrationService = registrationService;
    }

    @PostMapping("/registrar")
    public ResponseEntity <?> register(@RequestBody Usuario usuario) {

            log.info("Clave encriptada: ", passwordEncoder.encode(usuario.getUsuario()));
            usuario.setContrasenia(passwordEncoder.encode(usuario.getContrasenia()));
            return new ResponseEntity<>(registrationService.registrarUsuario(usuario), HttpStatus.CREATED);

    }


}
