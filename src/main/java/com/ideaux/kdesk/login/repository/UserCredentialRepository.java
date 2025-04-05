package com.ideaux.kdesk.login.repository;

import com.ideaux.kdesk.login.customData.UserRole;
import com.ideaux.kdesk.login.entity.UserCredentialEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
@Repository
public interface UserCredentialRepository extends JpaRepository<UserCredentialEntity, UUID>, JpaSpecificationExecutor<UserCredentialEntity> {
    Optional<UserCredentialEntity> findByPhoneNumberAndRole(String phoneNumber, UserRole role);

    void deleteByUserId(UUID userId);
}