package com.ideaux.kdesk.login.controller;

import com.ideaux.kdesk.login.model.SendOTPDTO;
import com.ideaux.kdesk.login.model.UserCredentialDto;
import com.ideaux.kdesk.login.model.UserLoginResponseDTO;
import com.ideaux.kdesk.login.service.LoginService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
@Slf4j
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

    @DeleteMapping("/remove/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public String create(@PathVariable UUID userId) {
                loginService.remove(userId);
        log.info( "Removed user id: {}", userId);
        return "Removed user id: " + userId;
    }

    @PutMapping("/activate/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public UserCredentialDto activateUser(@PathVariable UUID userId) {
        loginService.remove(userId);

        return loginService.activateUser(userId);
    }
    @PutMapping("/block/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public UserCredentialDto deActivate(@PathVariable UUID userId) {
        loginService.remove(userId);
        return loginService.deActivateUser(userId);
    }
}