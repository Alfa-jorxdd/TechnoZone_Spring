package com.proyecto.ventas_online.infrastructure.adapter.out.session.redis;

import com.proyecto.ventas_online.application.ports.out.SessionContext;
import com.proyecto.ventas_online.domain.exception.session.NoActiveSessionException;
import com.proyecto.ventas_online.domain.model.Role;
import com.proyecto.ventas_online.domain.model.Session;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Objects;
import java.util.UUID;

@Component
@Profile("redis")
public class RedisSessionContext implements SessionContext {

    private static final String SESSION_KEY =
            "ventas_online:session:current";

    private static final String SEPARATOR = "|";

    private final StringRedisTemplate redisTemplate;
    private final Duration sessionTtl;

    public RedisSessionContext(
            StringRedisTemplate redisTemplate,
            @Value("${app.session.ttl}") Duration sessionTtl
    ) {
        this.redisTemplate = redisTemplate;
        this.sessionTtl = sessionTtl;

        if (sessionTtl.isNegative() || sessionTtl.isZero()) {
            throw new IllegalArgumentException(
                    "Session TTL must be greater than zero"
            );
        }
    }

    @Override
    public void login(UUID userId, Role role) {

        Objects.requireNonNull(userId);
        Objects.requireNonNull(role);

        String value = userId + SEPARATOR + role.name();

        redisTemplate.opsForValue().set(
                SESSION_KEY,
                value,
                sessionTtl
        );
    }

    @Override
    public void logout() {
        redisTemplate.delete(SESSION_KEY);
    }

    @Override
    public UUID getCurrentUserId() {
        return requireSession().userId();
    }

    @Override
    public Role getCurrentRole() {
        return requireSession().role();
    }

    @Override
    public boolean isLoggedIn() {
        return Boolean.TRUE.equals(
                redisTemplate.hasKey(SESSION_KEY)
        );
    }

    private Session requireSession() {

        String value = redisTemplate.opsForValue().getAndExpire(SESSION_KEY, sessionTtl);

        if (value == null) {
            throw new NoActiveSessionException();
        }

        int separatorIndex = value.indexOf(SEPARATOR);

        if (separatorIndex <= 0 || separatorIndex == value.length() - 1) {
            throw new IllegalStateException(
                    "Invalid session data stored in Redis"
            );
        }

        try {
            UUID userId = UUID.fromString(
                    value.substring(0, separatorIndex)
            );

            Role role = Role.valueOf(
                    value.substring(separatorIndex + 1)
            );

            return new Session(userId, role);

        } catch (IllegalArgumentException ex) {
            throw new IllegalStateException(
                    "Could not deserialize session from Redis",
                    ex
            );
        }
    }
}
