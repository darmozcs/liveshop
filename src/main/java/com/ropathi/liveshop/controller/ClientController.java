package com.ropathi.liveshop.controller;

import com.ropathi.liveshop.model.dto.ClientDto;
import com.ropathi.liveshop.model.entity.ClientEntity;
import com.ropathi.liveshop.service.ClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService service;

    @GetMapping()
    public ResponseEntity<List<ClientEntity>> getClients(@RequestHeader("User-Id") Long id) {
        try {
            List<ClientEntity> userList = service.getClientsById(id);
            if (userList.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(userList, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<ClientEntity> create(@RequestHeader("User-Id") Long id, @RequestBody ClientDto clientDto) {
        try {
            return new ResponseEntity<ClientEntity>(service.save(clientDto, id), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping
    public ResponseEntity<ClientEntity> update(@RequestBody ClientDto clientDto) {
        try {
            Optional<ClientEntity> client = service.updateClient(clientDto);
            if (client.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<ClientEntity>(client.get(), HttpStatus.OK);
        } catch (Exception e) {
            log.info(e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        try {
            Optional<ClientEntity> user = service.deleteUserById(id);
            if (user.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return ResponseEntity.ok().build();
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
