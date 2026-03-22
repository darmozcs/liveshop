package com.ropathi.liveshop.mapper;

import com.ropathi.liveshop.model.dto.ClientDto;
import com.ropathi.liveshop.model.dto.UserDto;
import com.ropathi.liveshop.model.entity.ClientEntity;
import com.ropathi.liveshop.model.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapping {
    ClientDto ToDTO(ClientEntity user);
    ClientEntity ToEntity(ClientDto user);
}
