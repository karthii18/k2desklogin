package com.ideaux.kdesk.login.repository;

import com.ideaux.kdesk.login.entity.OtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface OtpEntityRepository extends JpaRepository<OtpEntity, UUID> {
    Optional<OtpEntity> findByPhoneNumberAndOtp(String phoneNumber, String otp);

}