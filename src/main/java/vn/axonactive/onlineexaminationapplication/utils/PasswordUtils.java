package vn.axonactive.onlineexaminationapplication.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordUtils {

    /**
     * Encrypts a password using the BCrypt algorithm.
     * Takes a plain string as input and returns an encrypted string.
     *
     * @param plainPassword The string to be encrypted.
     * @return encodedPassword An encrypted string.
     */
    public static String generatePassword(String plainPassword) {
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        return bCryptPasswordEncoder.encode(plainPassword);
    }

    /**
     * Compares an encrypted string with a plain string.
     *
     * @param plainPassword The password entered.
     * @param encodedPassword The already encrypted password.
     * @return true if the passwords match, false otherwise.
     */
    public static Boolean checkPassword(String plainPassword, String encodedPassword) {
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        return bCryptPasswordEncoder.matches(plainPassword, encodedPassword);
    }
}
