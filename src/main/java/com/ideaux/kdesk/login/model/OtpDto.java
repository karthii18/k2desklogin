package com.ideaux.kdesk.login.model;

import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO for {@link com.ideaux.kdesk.login.entity.OtpEntity}
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OtpDto {
    UUID otpId;
    String phoneNumber;
    String otp;
    LocalDateTime expiryTime;
    String userType;
    boolean used;
}