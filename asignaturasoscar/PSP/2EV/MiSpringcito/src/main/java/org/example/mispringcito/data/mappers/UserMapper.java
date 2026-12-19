package org.example.mispringcito.data.mappers;

import org.example.mispringcito.data.model.UserEntity;
import org.example.mispringcito.domain.model.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel="spring")
public interface UserMapper {

    User toModel(UserEntity entity);

    UserEntity toEntity(User user);

    List<User> toModels(List<UserEntity> entities);

}
