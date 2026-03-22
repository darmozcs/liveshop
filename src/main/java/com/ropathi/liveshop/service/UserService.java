package com.ropathi.liveshop.service;

import com.ropathi.liveshop.mapper.UserMapping;
import com.ropathi.liveshop.model.ResponseLogin;
import com.ropathi.liveshop.model.dto.RequestLogin;
import com.ropathi.liveshop.model.dto.UserDto;
import com.ropathi.liveshop.model.entity.ClientEntity;
import com.ropathi.liveshop.model.entity.UserEntity;
import com.ropathi.liveshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Log4j2
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final UserMapping mapper;

    public UserDto save(UserDto user) {
        UserEntity newUser = repository.save(mapper.ToEntity(user));
        return UserDto.builder().id(newUser.getId()).build();
}

    public Optional<UserEntity> getUserById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Optional<UserEntity> deleteUserById(Long id) {
        Optional<UserEntity> user = repository.findById(id);
        if(user.isPresent()) {
            repository.deleteById(id);
        }
        return user;
    }

    public Optional<UserEntity> updateUser(UserDto userRequest) {
        Optional<UserEntity> user = repository.findById(userRequest.getId());
        Optional<UserEntity> result = Optional.empty();
        if(user.isPresent()) {

            result = Optional.of(repository.save(mapper.ToEntity(userRequest)));
        }
        return result;
    }

    public Optional<ResponseLogin> validAuht(RequestLogin login) {
        UserEntity entity = repository.findByNombre(login.getUser());
        if(Objects.nonNull(entity) && entity.getPassword().equals(login.getPassword())) {
            return Optional.of(ResponseLogin.builder().id(entity.getId()).name(entity.getNombreEmpresa()).build());
        } else {
            return Optional.empty();
        }
    }

    /*public Page<UserEntity> search(SearchDto search) {
        Specification<UserEntity> spec = Specification.where(null);
        for (FilterDto filter : search.getFilters()) {
            spec = spec.and((Specification<UserEntity>) FilterSpecification.applyFilter(filter));
        }
        Pageable page = createPageable(search);
        return repository.findAll(spec, page);
    }*/
}
