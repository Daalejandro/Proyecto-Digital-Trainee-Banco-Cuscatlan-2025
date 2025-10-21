package org.bancocuscatlanproyecto.intraestructura.mapper;

import java.util.ArrayList;
import javax.annotation.processing.Generated;
import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.bancocuscatlanproyecto.intraestructura.entities.UsuarioEntity;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-21T00:03:11-0600",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.1 (Oracle Corporation)"
)
@Component
public class UsuarioMapperImpl implements UsuarioMapper {

    @Override
    public Usuario toUser(UsuarioEntity userEntity) {
        if ( userEntity == null ) {
            return null;
        }

        Usuario usuario = new Usuario();

        usuario.setId( userEntity.getId() );
        usuario.setUsuario( userEntity.getUsuario() );
        usuario.setNombre( userEntity.getNombre() );
        usuario.setApellido( userEntity.getApellido() );
        usuario.setEmail( userEntity.getEmail() );
        usuario.setDireccion( userEntity.getDireccion() );
        usuario.setTelefono( userEntity.getTelefono() );
        usuario.setContrasenia( userEntity.getContrasenia() );
        usuario.setUserType( userEntity.getUserType() );
        usuario.setFechacreado( userEntity.getFechacreado() );
        usuario.setFechaactualizacion( userEntity.getFechaactualizacion() );

        return usuario;
    }

    @Override
    public Iterable<Usuario> toUser(Iterable<UsuarioEntity> userEntities) {
        if ( userEntities == null ) {
            return null;
        }

        ArrayList<Usuario> iterable = new ArrayList<Usuario>();
        for ( UsuarioEntity usuarioEntity : userEntities ) {
            iterable.add( toUser( usuarioEntity ) );
        }

        return iterable;
    }

    @Override
    public UsuarioEntity toUserEntity(Usuario usuario) {
        if ( usuario == null ) {
            return null;
        }

        UsuarioEntity usuarioEntity = new UsuarioEntity();

        usuarioEntity.setId( usuario.getId() );
        usuarioEntity.setUsuario( usuario.getUsuario() );
        usuarioEntity.setNombre( usuario.getNombre() );
        usuarioEntity.setApellido( usuario.getApellido() );
        usuarioEntity.setEmail( usuario.getEmail() );
        usuarioEntity.setDireccion( usuario.getDireccion() );
        usuarioEntity.setTelefono( usuario.getTelefono() );
        usuarioEntity.setContrasenia( usuario.getContrasenia() );
        usuarioEntity.setUserType( usuario.getUserType() );
        usuarioEntity.setFechacreado( usuario.getFechacreado() );
        usuarioEntity.setFechaactualizacion( usuario.getFechaactualizacion() );

        return usuarioEntity;
    }
}
