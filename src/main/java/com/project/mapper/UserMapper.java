package com.project.mapper;

import com.project.dto.UsersDTO;
import com.project.model.Users;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    //Map Entity -> DTO
    UsersDTO usersToUsersDTO(Users users);

    //Map DTO -> Entity
    @Mapping(target = "id",ignore = true)
    Users usersDTOToUsers(UsersDTO usersDTO);
}
