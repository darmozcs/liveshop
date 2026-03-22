package com.ropathi.liveshop.model.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "clients", schema = "public")
@Entity
public class ClientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    private String nombre;

    private String apodo;

    private String telefono;

    private String departamento;

    private String correo;

    private String cedula;

    private String direccion;

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
