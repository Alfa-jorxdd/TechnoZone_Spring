package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.inmemory.model;

import com.proyecto.ventas_online.domain.model.Role;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.util.UUID;

@Getter
@ToString
@Builder
public class UserEntity {
    private final UUID id;
    private final String name;
    private final String lastname;
    private final String email;
    private final String passwordHash;
    private final Role role;
}
