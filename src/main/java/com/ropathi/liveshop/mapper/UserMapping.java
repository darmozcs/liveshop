package com.ropathi.liveshop.mapper;

import com.ropathi.liveshop.model.dto.UserDto;
import com.ropathi.liveshop.model.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapping {
    UserDto ToDTO(UserEntity user);
    UserEntity ToEntity(UserDto user);
}
