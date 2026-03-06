package util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

import exception.SecurityException;

public class PasswordUtil {
    private static final String ALGORITHM = "SHA-256";
    private static final int SALT_LENGTH = 16;

    /**
     * Hash password with salt
     * @param password Plain text password
     * @return Hashed password in format: salt:hash
     */
    public static String hashPassword(String password) {
        try {
            SecureRandom random = new SecureRandom();
            byte[] salt = new byte[SALT_LENGTH];
            random.nextBytes(salt);

            String hash = hashWithSalt(password, salt);
            String saltBase64 = Base64.getEncoder().encodeToString(salt);
            
            return saltBase64 + ":" + hash;
        } catch (NoSuchAlgorithmException e) {
            throw new SecurityException("Failed to hash password", e);
        }
    }

    /**
     * Verify password against stored hashed password
     * @param password Plain text password to verify
     * @param hashedPassword Stored hashed password (format: salt:hash)
     * @return true if password matches, false otherwise
     */
    public static boolean verifyPassword(String password, String hashedPassword) {
        if (password == null || hashedPassword == null || hashedPassword.isEmpty()) {
            return false;
        }

        try {
            String[] parts = hashedPassword.split(":");
            if (parts.length != 2) {
                // If format is incorrect, may be old password without salt
                // Fallback: hash directly and compare
                return hashPasswordSimple(password).equals(hashedPassword);
            }

            String saltBase64 = parts[0];
            String storedHash = parts[1];

            byte[] salt = Base64.getDecoder().decode(saltBase64);
            String computedHash = hashWithSalt(password, salt);

            return computedHash.equals(storedHash);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Hash password with salt
     */
    private static String hashWithSalt(String password, byte[] salt) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance(ALGORITHM);
        digest.update(salt);
        byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(hashBytes);
    }

    /**
     * Simple password hash (without salt) - for backward compatibility
     */
    private static String hashPasswordSimple(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance(ALGORITHM);
            byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new SecurityException("Failed to hash password", e);
        }
    }
}
