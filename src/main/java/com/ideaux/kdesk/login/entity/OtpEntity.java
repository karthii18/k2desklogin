package com.ideaux.kdesk.login.entity;

import com.ideaux.kdesk.login.customData.UserRole;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OtpEntity {
    @Id
    @Column(name = "otp_id", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID otpId;
    private String phoneNumber;
    private String otp;
    private LocalDateTime expiryTime;
    @Enumerated(EnumType.STRING)
    private UserRole userType;
    private boolean used;
}