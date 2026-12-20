package org.example.mispringcito.domain.services;

import jakarta.servlet.http.HttpSession;
import org.example.mispringcito.data.mappers.UserMapper;
import org.example.mispringcito.data.model.UserEntity;
import org.example.mispringcito.data.repositories.UserRepository;
import org.example.mispringcito.domain.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public  UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    public Optional<User> login(String username, String password, HttpSession session) {
        Optional<UserEntity> entity = userRepository.findByUsername(username);

        if (entity.isPresent()&&passwordEncoder.matches(password,entity.get().getPassword())) {
            session.setAttribute("user", entity);
            return Optional.ofNullable(userMapper.toModel(entity.get()));
        }
        return Optional.empty();
    }

    public boolean existsByName(String name) {
        return userRepository.existsByName(name);
    }

    public Optional<User> findByActivateCode(String code) {
        Optional<UserEntity> entity = userRepository.findByActivateCode(code);
        return entity.map(userMapper::toModel);
    }

    public User save(User user) {
        UserEntity userEntity = userMapper.toEntity(user);
        UserEntity savedUser = userRepository.save(userEntity);
        return userMapper.toModel(savedUser);
    }

    public boolean isAuthenticated(HttpSession session) {
        return session.getAttribute("user") != null;
    }





}
