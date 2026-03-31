package com.north.dentalclinic.shared.mapper;

import com.north.dentalclinic.shared.dto.UserDto;
import com.north.dentalclinic.user.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(UserDto userDto);
}
