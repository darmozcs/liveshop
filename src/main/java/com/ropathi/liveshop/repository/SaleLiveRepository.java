package com.ropathi.liveshop.repository;

import com.ropathi.liveshop.model.entity.SaleLiveEntity;
import com.ropathi.liveshop.model.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface SaleLiveRepository extends JpaRepository<SaleLiveEntity, Long> {
    List<SaleLiveEntity> findByUser(UserEntity build);
}
