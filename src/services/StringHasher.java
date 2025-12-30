package services;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class StringHasher {
    private static final String algorithm = "SHA-256";

    public static String hash(String string) {
        try {
            MessageDigest md = MessageDigest.getInstance(algorithm);
            byte[] messageDigest = md.digest(string.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
