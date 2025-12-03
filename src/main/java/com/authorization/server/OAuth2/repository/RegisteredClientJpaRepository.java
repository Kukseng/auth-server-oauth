package com.authorization.server.OAuth2.repository;

import com.authorization.server.OAuth2.domain.RegisteredClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RegisteredClientJpaRepository
        extends JpaRepository<RegisteredClientEntity, String> {
    Optional<RegisteredClientEntity> findByClientId(String clientId);
    void deleteByClientId(String clientId);
}
