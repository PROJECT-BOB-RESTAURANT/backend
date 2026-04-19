package com.bob.backend.repository;

import com.bob.backend.entity.UserEntity;
import com.bob.backend.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findByUsername(String username);

    boolean existsByUsername(String username);

    List<UserEntity> findByUsernameContainingIgnoreCaseOrderByUsernameAsc(String username);

    boolean existsByRoleAndIdNot(UserRole role, UUID id);
}

