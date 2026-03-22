package com.ropathi.liveshop.repository;

import com.ropathi.liveshop.model.entity.ClientEntity;
import com.ropathi.liveshop.model.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientRepository extends JpaRepository<ClientEntity, Long> {
    List<ClientEntity> findByUser(UserEntity build);
}
