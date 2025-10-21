package org.bancocuscatlanproyecto.intraestructura.mapper;

import org.bancocuscatlanproyecto.intraestructura.entities.UsuarioEntity;
import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring") //Para indicarle en donde la utilizaremos
public interface UsuarioMapper {

    @Mappings(
            {
                    @Mapping(source = "id",target = "id"),
                    @Mapping(source = "usuario",target = "usuario"),
                    @Mapping(source = "nombre",target = "nombre"),
                    @Mapping(source = "apellido",target = "apellido"),
                    @Mapping(source = "email",target = "email"),
                    @Mapping(source = "direccion",target = "direccion"),
                    @Mapping(source = "telefono",target = "telefono"),
                    @Mapping(source = "contrasenia",target = "contrasenia"),
                    @Mapping(source = "userType",target = "userType"),
                    @Mapping(source = "fechacreado",target = "fechacreado"),
                    @Mapping(source = "fechaactualizacion",target = "fechaactualizacion"),

            }
    )
    Usuario toUser(UsuarioEntity userEntity) ;//Para convertir de la entidad UserEntity a User utilizando Map

    Iterable<Usuario> toUser(Iterable<UsuarioEntity> userEntities); //Para retornar una lista de usuarios convertida de UserEntity

    @InheritConfiguration   //Configuracion Inversa
    UsuarioEntity toUserEntity(Usuario usuario) ; // Para convertir User -> UserEntity


}

