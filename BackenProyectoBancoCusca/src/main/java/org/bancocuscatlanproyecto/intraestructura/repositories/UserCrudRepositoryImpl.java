package org.bancocuscatlanproyecto.intraestructura.repositories;

import org.bancocuscatlanproyecto.intraestructura.mapper.UsuarioMapper;
import org.bancocuscatlanproyecto.domain.model.Usuario;
import org.bancocuscatlanproyecto.domain.port.IUsuarioServicio;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserCrudRepositoryImpl implements IUsuarioServicio {

    private final IUsuarioRepositoryCrud userRepository;
    private final UsuarioMapper userMapper;

    public UserCrudRepositoryImpl(UsuarioMapper userMapper, IUsuarioRepositoryCrud userRepository) {
        this.userMapper = userMapper;
        this.userRepository = userRepository;
    }
    @Override
    public Usuario save(Usuario usuario) {
        return userMapper.toUser(userRepository.save(userMapper.toUserEntity(usuario)));
    }

    @Override
    public Usuario findByEmail(String email) {
        return userMapper.toUser(userRepository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Usuario no encontrado")
        ));
    }

    @Override
    public Usuario findById(Integer id) {
        return  userMapper.toUser(userRepository.findById(id).get());
    }

    @Override
    public Iterable<Usuario> findAll() {
        return userMapper.toUser(userRepository.findAll());
    }

    @Override
    public Optional<Usuario> findByEmailOptional(String email) {
        return userRepository.findByEmail(email).map(userMapper::toUser);
    }

}
