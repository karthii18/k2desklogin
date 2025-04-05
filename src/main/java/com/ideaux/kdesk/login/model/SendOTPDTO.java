package com.ideaux.kdesk.login.model;

import com.ideaux.kdesk.login.customData.UserRole;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class SendOTPDTO {
    String mobileNumber;
    UserRole userType;
    String otp;
}
