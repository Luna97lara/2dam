package org.example.examen.domain.services;

import jakarta.servlet.http.HttpSession;
import org.example.examen.data.UserRepository;
import org.example.examen.data.mappers.UsuarioMapper;
import org.example.examen.data.modelo.UserEntity;
import org.example.examen.domain.modelo.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioMapper usuarioMapper;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, UsuarioMapper usuarioMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.usuarioMapper = usuarioMapper;
    }

    public List<Usuario> findAll(){
        return usuarioMapper.toModelList(userRepository.findAll());
    }

    public Optional<Usuario> findById(long id){
        return userRepository.findById(id)
                .map(usuarioMapper::toModel);
    }

    public Optional<Usuario> login(String username, String password, HttpSession session) {
        Optional<UserEntity> entity = userRepository.findByName(username);

        if (entity.isPresent()&&passwordEncoder.matches(password,entity.get().getPassword())) {
            session.setAttribute("user", entity);
            return Optional.ofNullable(usuarioMapper.toModel(entity.get()));
        }
        return Optional.empty();
    }

    public boolean existsByName(String name) {
        return userRepository.existsByName(name);
    }


    public Optional<Usuario> findByActivateCode(String code) {
        Optional<UserEntity> entity = userRepository.findByCodigoActivacion(code);
        return entity.map(usuarioMapper::toModel);
    }

    public Usuario save(Usuario user) {
        UserEntity userEntity = usuarioMapper.toEntity(user);
        UserEntity savedUser = userRepository.save(userEntity);
        return usuarioMapper.toModel(savedUser);
    }

    public boolean isAuthenticated(HttpSession session) {
        return session.getAttribute("user") != null;
    }

}
