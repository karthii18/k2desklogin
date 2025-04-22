package com.ideaux.kdesk.login.repository;

import com.ideaux.kdesk.login.customData.UserRole;
import com.ideaux.kdesk.login.entity.UserCredentialEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
@Repository
public interface UserCredentialRepository extends JpaRepository<UserCredentialEntity, UUID>, JpaSpecificationExecutor<UserCredentialEntity> {
    Optional<UserCredentialEntity> findByPhoneNumberAndRoleAndIsActiveTrue(String phoneNumber, UserRole role);
    Optional<UserCredentialEntity> findByPhoneNumberAndRoleInAndIsActiveTrue(String phoneNumber, List<UserRole> roles);
    void deleteByUserId(UUID userId);

    Optional<UserCredentialEntity> findByUserId(UUID userId);
}