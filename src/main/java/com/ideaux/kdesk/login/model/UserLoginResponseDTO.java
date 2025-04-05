package com.ideaux.kdesk.login.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ideaux.kdesk.login.customData.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserLoginResponseDTO {

    @JsonProperty("UserId")
    private UUID userId;

    @JsonProperty("Email")
    private String email;

    @JsonProperty("Role")
    private UserRole role;

    @JsonProperty("Token")
    private String token;

    @JsonProperty("Message")
    private String message;
}
