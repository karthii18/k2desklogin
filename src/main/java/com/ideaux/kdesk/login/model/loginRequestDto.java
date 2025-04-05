package com.ideaux.kdesk.login.model;

import com.ideaux.kdesk.login.customData.UserRole;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import jakarta.validation.constraints.Pattern;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class loginRequestDto {
    @Pattern(regexp = "^(\\+91[\\-\\s]?)?[6789]\\d{9}$", message = "Please enter a valid Indian phone number")
    private String mobileNumber;
    @NotBlank(message = "User's role cannot be Empty")
    private UserRole role;
}
