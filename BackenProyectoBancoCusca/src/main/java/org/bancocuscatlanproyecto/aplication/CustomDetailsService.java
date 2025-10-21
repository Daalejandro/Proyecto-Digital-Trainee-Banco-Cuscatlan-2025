package org.bancocuscatlanproyecto.aplication;

import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomDetailsService implements UserDetailsService {
    private UsuarioServicio usuarioServicio;

    public CustomDetailsService(UsuarioServicio usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    @Override //Retornamos un obj tipo UserDetils con los datos del usuario de la DB
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioServicio.findByEmail(email);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + email);
        }

        return org.springframework.security.core.userdetails.User.builder().username(usuario.getEmail())
                .password(usuario.getContrasenia()).roles(usuario.getUserType().name()).build();

    }
}
