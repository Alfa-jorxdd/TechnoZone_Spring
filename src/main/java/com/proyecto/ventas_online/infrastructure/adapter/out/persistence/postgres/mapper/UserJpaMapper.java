package com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.mapper;

import com.proyecto.ventas_online.domain.model.User;
import com.proyecto.ventas_online.infrastructure.adapter.out.persistence.postgres.entity.UserJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class UserJpaMapper {
    public UserJpaEntity toEntity(User u) {
        UserJpaEntity e = new UserJpaEntity();
        e.setId(u.getId());
        e.setName(u.getName());               // (adapta) getters de tu User
        e.setLastname(u.getLastname());
        e.setEmail(u.getEmail());
        e.setPasswordHash(u.getPasswordHash());
        e.setRole(u.getRole());
        return e;
    }

    public User toDomain(UserJpaEntity e) {
        return User.reconstitute(e.getId(), e.getName(), e.getLastname(),
                e.getEmail(), e.getPasswordHash(), e.getRole());
    }
}