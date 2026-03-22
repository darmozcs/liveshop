package com.ropathi.liveshop.service;

import com.ropathi.liveshop.mapper.ClientMapping;
import com.ropathi.liveshop.mapper.UserMapping;
import com.ropathi.liveshop.model.ResponseLogin;
import com.ropathi.liveshop.model.dto.ClientDto;
import com.ropathi.liveshop.model.dto.RequestLogin;
import com.ropathi.liveshop.model.dto.UserDto;
import com.ropathi.liveshop.model.entity.ClientEntity;
import com.ropathi.liveshop.model.entity.UserEntity;
import com.ropathi.liveshop.repository.ClientRepository;
import com.ropathi.liveshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Log4j2
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository repository;
    private final ClientMapping mapper;

    public ClientEntity save(ClientDto clientDto, Long id) {
        ClientEntity toSave = mapper.ToEntity(clientDto);
        toSave.setUser(UserEntity.builder().id(id).build());
        return repository.save(toSave);
    }

    public List<ClientEntity> getClientsById(Long id) {
        return repository.findByUser(UserEntity.builder().id(id).build());
    }

    public Optional<ClientEntity> updateClient(ClientDto clientDto) {
        log.info(clientDto.toString());
        Optional<ClientEntity> client = repository.findById(clientDto.getId());
        Optional<ClientEntity> result = Optional.empty();
        if(client.isPresent()) {
            ClientEntity toSave = mapper.ToEntity(clientDto);
            toSave.setUser(client.get().getUser());
            result = Optional.of(repository.save(toSave));
            return result;
        }
        return result;
    }

    @Transactional
    public Optional<ClientEntity> deleteUserById(Long id) {
        Optional<ClientEntity> client = repository.findById(id);
        if(client.isPresent()) {
            repository.deleteById(id);
        }
        return client;
    }
}
