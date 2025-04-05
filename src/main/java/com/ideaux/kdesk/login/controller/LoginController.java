package com.ideaux.kdesk.login.controller;

import com.ideaux.kdesk.login.model.SendOTPDTO;
import com.ideaux.kdesk.login.model.UserCredentialDto;
import com.ideaux.kdesk.login.model.UserLoginResponseDTO;
import com.ideaux.kdesk.login.service.LoginService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class LoginController {
    private LoginService loginService;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.OK)
    public UserCredentialDto create(@RequestBody @Valid UserCredentialDto dto) {
       return loginService.createRecord(dto);
    }

    @PostMapping("/send-otp")
    public SendOTPDTO sendOtp(@RequestBody SendOTPDTO request){

        return loginService.processSendOtpRequest(request);
    }

    @PostMapping("/verifyOtp")
    public UserLoginResponseDTO verifyOtpLogin(@RequestBody SendOTPDTO request)  {
        return loginService.loginThroughOTP(request);
    }
}