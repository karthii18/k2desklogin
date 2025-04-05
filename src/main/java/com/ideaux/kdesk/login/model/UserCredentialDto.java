package com.ideaux.kdesk.login.model;

import com.ideaux.kdesk.login.customData.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

/**
 * DTO for {@link com.ideaux.kdesk.login.entity.UserCredentialEntity}
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserCredentialDto {
    private UUID credentialId;
    private UUID userId;
    @NotBlank(message = "UserName should not be empty")
    private String username;
    private String password;
    @Pattern(regexp = "^(\\+91[\\-\\s]?)?[6789]\\d{9}$", message = "Please enter a valid Indian phone number")
    private String phoneNumber;
    @NotBlank(message = "Email Should not  be empty")
    @Email(message = "Email Should be valid")
    private String email;
    @NotNull(message = "User's role cannot be Empty")
    private UserRole role;
}