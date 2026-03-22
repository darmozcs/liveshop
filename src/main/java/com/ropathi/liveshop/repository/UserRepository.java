package com.ropathi.liveshop.repository;

import com.ropathi.liveshop.model.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByNombre(String user);
}
