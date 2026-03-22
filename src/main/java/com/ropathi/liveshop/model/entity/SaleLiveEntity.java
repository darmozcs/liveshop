package com.ropathi.liveshop.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "sale_live", schema = "public")
@Entity
public class SaleLiveEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)

    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    private Integer totalSale;
    private Integer totalClients;
    private Integer totalPurchases;

    private LocalDateTime dateStart;
    private LocalDateTime dateFinish;

    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PurchaseEntity> purchases;
}
