//package com.example.final1.mapper;
//
//import com.example.final1.dto.UserRequestDTO;
//import com.example.final1.dto.UserResponseDTO;
//import com.example.final1.models.User;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//
//@Mapper(componentModel = "spring")
//public interface UserMapper {
//
//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "createdAt", ignore = true)
//    @Mapping(target = "permissions", ignore = true)
//    User toEntity(UserRequestDTO dto);
//
//    @Mapping(target = "roles", expression = "java(user.getPermissions().stream().map(p -> p.getRole()).toList())")
//    UserResponseDTO toDto(User user);
//}
package com.example.final1.mappers;

import com.example.final1.dto.UserRequestDTO;
import com.example.final1.dto.UserResponseDTO;
import com.example.final1.models.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserRequestDTO dto);
    UserResponseDTO toDto(User user);
}