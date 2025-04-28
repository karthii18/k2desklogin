package com.ideaux.kdesk.login.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
public class SmsService {

    @Value("${sms.api.url:http://retailsms.nettyfish.com/api/mt/SendSMS}")
    private String smsApiUrl;

    @Value("${sms.api.user:KDESKINNOVATIONS}")
    private String smsUser;

    @Value("${sms.api.password:Netty@25}")
    private String smsPassword;

    @Value("${sms.api.senderid:KDESKI}")
    private String smsSenderId;

    private final RestTemplate restTemplate;

    public SmsService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Sends OTP via SMS to the provided phone number
     *
     * @param phoneNumber The phone number to send SMS to (with country code)
     * @param otp The OTP to be sent
     * @return true if SMS was sent successfully, false otherwise
     */
    public boolean sendOtp(String phoneNumber, String otp) {
        try {
            // Prepare the message text
            String messageText = String.format(
                    "Dear user, %s is your OTP to login into K2DESK App. Do not share with anyone K2DESK",
                    otp
            );
            if(phoneNumber.contains("+"))
                phoneNumber=phoneNumber.replace("+","");

            // URL encode each parameter
            String encodedUser = URLEncoder.encode(smsUser, StandardCharsets.UTF_8);
            String encodedPassword = URLEncoder.encode(smsPassword, StandardCharsets.UTF_8);
            String encodedSenderId = URLEncoder.encode(smsSenderId, StandardCharsets.UTF_8);
            String encodedText = URLEncoder.encode(messageText, StandardCharsets.UTF_8);
            String encodedPhone = URLEncoder.encode(phoneNumber, StandardCharsets.UTF_8);

            // Build the URL with encoded parameters
            String url = String.format(
                    "%s?user=%s&password=%s&senderid=%s&channel=Trans&DCS=0&flashsms=0&number=%s&text=%s&route=4",
                    smsApiUrl, encodedUser, encodedPassword, encodedSenderId, encodedPhone, encodedText
            );

            // Make the request
            URI uri = new URI(url);
            String response = restTemplate.getForObject(uri, String.class);

            log.info("SMS sent to {} with response: {}", phoneNumber, response);
            return true;

        } catch (Exception e) {
            log.error("SMS exception", e);
            return false;
        }
    }
}