package com.ropathi.liveshop.controller;

import com.ropathi.liveshop.model.dto.UserDto;
import com.ropathi.liveshop.model.entity.UserEntity;
import com.ropathi.liveshop.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public ResponseEntity<UserDto> create(@RequestBody UserDto user) {
        try {
            return new ResponseEntity<UserDto>(service.save(user), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserEntity> getById(@PathVariable Long id) {
        try {
            Optional<UserEntity> user = service.getUserById(id);
            if (user.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<UserEntity>(user.get(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UserEntity> delete(@PathVariable Long id) {
        try {
            Optional<UserEntity> user = service.deleteUserById(id);
            if (user.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<UserEntity>(user.get(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping
    public ResponseEntity<UserEntity> update(@RequestBody UserDto userRequest) {
        try {
            Optional<UserEntity> user = service.updateUser(userRequest);
            if (user.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<UserEntity>(user.get(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /*@PostMapping("/search")
    public ResponseEntity<PagedModel<EntityModel<UserEntity>>> search(@RequestBody SearchDto search, PagedResourcesAssembler<UserEntity> assembler) {
        try {
            Page<UserEntity> entityList = service.search(search);
            if (entityList.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            PagedModel<EntityModel<UserEntity>> pagedModel = assembler.toModel(entityList);
            return new ResponseEntity<>(pagedModel, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }*/
}
