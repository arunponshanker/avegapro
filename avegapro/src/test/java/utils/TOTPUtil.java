package utils;

import com.warrenstrange.googleauth.GoogleAuthenticator;

public class TOTPUtil {

    private final GoogleAuthenticator gAuth = new GoogleAuthenticator();

    public String getOTP(String secretKey) {

        int code = gAuth.getTotpPassword(secretKey);

        return String.format("%06d", code);
    }
}