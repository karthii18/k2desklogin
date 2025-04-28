package com.ideaux.kdesk.login.service;

import com.ideaux.kdesk.login.customData.UserRole;
import com.ideaux.kdesk.login.entity.OtpEntity;
import com.ideaux.kdesk.login.entity.UserCredentialEntity;
import com.ideaux.kdesk.login.exception.BadRequestException;
import com.ideaux.kdesk.login.exception.RecordNotFoundException;
import com.ideaux.kdesk.login.model.SendOTPDTO;
import com.ideaux.kdesk.login.model.UserCredentialDto;
import com.ideaux.kdesk.login.model.UserLoginResponseDTO;
import com.ideaux.kdesk.login.repository.OtpEntityRepository;
import com.ideaux.kdesk.login.repository.UserCredentialRepository;
import com.ideaux.kdesk.login.util.JwtUtil;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

import static com.ideaux.kdesk.login.constants.ApplicationConstants.*;
@Slf4j
@Service
@AllArgsConstructor
public class LoginService {
    private UserCredentialRepository userCredentialRepository;
    private OtpEntityRepository otpEntityRepository;
    private ModelMapper modelMapper;
    private EmailService emailService;
    private JwtUtil jwtUtil;
    private SmsService smsService;

    public UserCredentialDto createRecord(UserCredentialDto dto) {
        return modelMapper.map(
                userCredentialRepository.save(
                        modelMapper.map(dto, UserCredentialEntity.class))
                , UserCredentialDto.class);
    }

    public SendOTPDTO processSendOtpRequest(SendOTPDTO request) {
        String mobileNumber = request.getMobileNumber();
        UserCredentialEntity user;
        if(request.getUserType()==UserRole.PROVIDER) {
            user = userCredentialRepository.findByPhoneNumberAndRoleInAndIsActiveTrue(
                            mobileNumber,
                            Arrays.asList(UserRole.PROVIDER, UserRole.ADMIN)
                    )
                    .orElseThrow(() -> new RecordNotFoundException("user not found"));
        }else {
            user = userCredentialRepository.findByPhoneNumberAndRoleAndIsActiveTrue(mobileNumber, request.getUserType())
                    .orElseThrow(() -> new RecordNotFoundException("user not found"));
        }
        String email = user.getEmail();
        String otp = generateOtp();

        emailService.sendEmail(email, OTP_EMAIL_SUBJECT,
                String.format(OTP_EMAIL_BODY, otp));
        if (sendOtp(otp, mobileNumber, request.getUserType()))

            return SendOTPDTO
                    .builder()
                    .mobileNumber(mobileNumber)
                    .userType(request.getUserType())
                    .build();
        else throw new BadRequestException(CANNOT_SENT_OTP);

    }

    public String generateOtp() {
        Random random = new Random();
        int otpNumber = 100000 + random.nextInt(900000); // Generates 6-digit OTP
        return String.valueOf(otpNumber);
    }

    public boolean sendOtp(String otp, String mobileNumber, UserRole UserType) {
  if(smsService.sendOtp(mobileNumber,otp))
  {

            otpEntityRepository.save(
                    OtpEntity.builder()
                            .used(false)
                            .phoneNumber(mobileNumber)
                            .userType(UserType)
                            .otp(otp)
                            .expiryTime(LocalDateTime.now().plusMinutes(OTP_VALIDITY_MINUTES))
                            .build()
            );
            log.info("Send OTP to user {} with otp {}", mobileNumber, otp);
            return true;
  }
        else return false;

    }

    public UserLoginResponseDTO loginThroughOTP(SendOTPDTO request) {
        OtpEntity otpDetails = verifyOtp(request.getMobileNumber(), request.getOtp());
        UserCredentialEntity userCredential = userCredentialRepository.findByPhoneNumberAndRoleAndIsActiveTrue(otpDetails.getPhoneNumber(), otpDetails.getUserType())
                .orElseThrow(() -> new RecordNotFoundException("user not found"));

        String token = jwtUtil.generateToken(userCredential.getEmail(), userCredential.getRole());
        return UserLoginResponseDTO.builder()
                .userId(userCredential.getUserId())
                .email(userCredential.getEmail())
                .role(userCredential.getRole())
                .token(token)
                .message("Login successful")
                .build();

    }


    public OtpEntity verifyOtp(String phoneNumber, String otp) {
        OtpEntity otpDetails = otpEntityRepository.findByPhoneNumberAndOtp(phoneNumber, otp)
                .orElseThrow(() -> new RecordNotFoundException("user not found"));


        // Check if OTP is expired or used
        if (otpDetails.isUsed() || LocalDateTime.now().isAfter(otpDetails.getExpiryTime())) {
            throw new BadRequestException("Expired OTP");
        }

        otpDetails.setUsed(true);
        otpEntityRepository.save(otpDetails);
        return otpEntityRepository.save(otpDetails);

    }
    @Transactional
    public void remove(UUID userId) {
        userCredentialRepository.deleteByUserId(userId);
    }

    public UserCredentialDto activateUser(UUID userId) {
    UserCredentialEntity user=userCredentialRepository.findByUserId(userId)
            .orElseThrow(() -> new RecordNotFoundException("user not found"));
        user.setActive(true);
        return modelMapper.map(userCredentialRepository.save(user),UserCredentialDto.class);
    }

    public UserCredentialDto deActivateUser(UUID userId) {
        UserCredentialEntity user=userCredentialRepository.findByUserId(userId)
                .orElseThrow(() -> new RecordNotFoundException("user not found"));
        user.setActive(false);
        return modelMapper.map(userCredentialRepository.save(user),UserCredentialDto.class);
    }
}

