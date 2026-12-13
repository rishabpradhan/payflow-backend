package com.infrastructure.security;

import com.domain.service.PasswordHasher;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.text.Normalizer;
import java.util.Arrays;
import java.util.HexFormat;

@Component
public class Pbkdf2PasswordHasher implements PasswordHasher {

    // max length of password length
    private static final int MAX_LENGTH = 1024;
    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";

    private static final int SALT_BYTES = 16;
    private static final int HASH_BYTES = 32;

    private static final int ITERATIONS = 600_000;
    private static final String PREFIX = "pbkdf2_sha256";

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final HexFormat HEX = HexFormat.of();


    @Override
    public String hashPassword(String rawPassword) {
        checkPassword(rawPassword);
        byte[] salt = new byte[SALT_BYTES];
        RANDOM.nextBytes(salt);
        byte [] hash = derive(rawPassword, salt, ITERATIONS, HASH_BYTES);
        return PREFIX + "$" + ITERATIONS + "$" + HEX.formatHex(salt) + "$" + HEX.formatHex(hash);
    }

    @Override
    public Boolean matchesPassword(String rawPassword, String hashedPassword) {
      checkPassword(rawPassword);
      if(hashedPassword == null){
          return false;
      }
      String[] parts = hashedPassword.split("\\$");
      if(parts.length != 4 || !PREFIX.equals(parts[0])){
            return false;
      }
      try {
        int interations = Integer.parseInt(parts[1]);
        byte[] salt = HEX.parseHex(parts[2]);
        byte[] expectedHash = HEX.parseHex(parts[3]);

        byte[] actualHash = derive(rawPassword, salt, interations, expectedHash.length);

        return MessageDigest.isEqual(actualHash, expectedHash);
      } catch (IllegalArgumentException e) {
          return false;
      }

    }

    private static byte[] derive(String rawPassword, byte[] salt , int iterations, int bytes){
        char[] chars = Normalizer.normalize(rawPassword, Normalizer.Form.NFKC).toCharArray();
        PBEKeySpec spec = new PBEKeySpec(chars, salt, iterations, bytes * 8);
        try{
            return  SecretKeyFactory.getInstance(ALGORITHM).generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Failed to hash password", e);
        } finally {
            spec.clearPassword();
            Arrays.fill(chars ,'\0');
        }
    }
    private static void checkPassword(String rawPassword){

        if(rawPassword == null || rawPassword.length() > MAX_LENGTH){
            throw new IllegalArgumentException("Invalid Password Input");
        }
    }
}
