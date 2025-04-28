package com.ideaux.kdesk.login.constants;

public class ApplicationConstants {
    public static final long OTP_VALIDITY_MINUTES = 5;



    public static final String USER_NOT_FOUND = "User not found";
    public static final String EMAIL_NOT_FOUND = "Email not found";
    public static final String ROLE_NOT_FOUND = "Role not found";


    public static final String CANNOT_SENT_OTP = "Cannot send otp,Please try again";

    public static final String OTP_EMAIL_SUBJECT = "OTP for login KDesk";
    public static final String OTP_EMAIL_BODY = "Dear User, the OTP for login into KDesk is %s";

    public static final String SMS_URL="http://retailsms.nettyfish.com/api/mt/SendSMS?user=KDESKINNOVATIONS&password=Netty@25&senderid=KDESKI&channel=Trans&DCS=0&flashsms=0&number=%s&text=Dear user, %s is your OTP to login into K2DESK App. Do not share with anyone K2DESK&route=4";


}
