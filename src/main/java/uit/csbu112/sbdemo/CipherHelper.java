package uit.csbu112.sbdemo;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class CipherHelper {

    public final String secret = "SUPERSECRETKEY";
    private static final String AES_ALGORITHM = "AES/CBC/PKCS5Padding";

    private static String hashEncode(String input) {
        try {
            // Get a SHA-256 MessageDigest instance
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            // Compute the SHA-256 hash of the input
            byte[] hash = digest.digest(input.getBytes());

            // Encode the hash into Base64
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not found", e);
        }
    }

    public static String encrypt(String input, String privateKey) throws Exception {

        // Generate a random IV (Initialization Vector)
        byte[] iv = new byte[16]; // 128-bit IV
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(iv);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        System.out.println("iv: " + Base64.getEncoder().encodeToString(iv));


        // Hash the private key to ensure it is 256 bits
        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        // Compute the SHA-256 hash of the input
        byte[] key = digest.digest(privateKey.getBytes());
        System.out.println("key: " + Base64.getEncoder().encodeToString(key));

        // Create AES key specification
        SecretKeySpec secretKey = new SecretKeySpec(key, "AES");

        // Initialize the cipher for encryption
        Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);

        // Perform the encryption
        byte[] encryptedBytes = cipher.doFinal(input.getBytes());
        System.out.println("encrypted bytes " + Base64.getEncoder().encodeToString(encryptedBytes));

        // Combine IV and encrypted data
        byte[] combined = new byte[iv.length + encryptedBytes.length];
        System.arraycopy(iv, 0, combined, 0, iv.length);
        System.arraycopy(encryptedBytes, 0, combined, iv.length, encryptedBytes.length);

        // Encode the result as Base64
        return Base64.getEncoder().encodeToString(combined);
    }

    public static String decrypt(String base64EncryptedData, String privateKey) throws Exception {
        // Decode the Base64-encoded data
        byte[] encryptedData = Base64.getDecoder().decode(base64EncryptedData);

        // Extract the IV (first 16 bytes) from the encrypted data
        byte[] iv = new byte[16];
        System.arraycopy(encryptedData, 0, iv, 0, iv.length);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        System.out.println("Decrypt iv: " + Base64.getEncoder().encodeToString(iv));

        // Extract the actual encrypted data (after the IV)
        byte[] encryptedBytes = new byte[encryptedData.length - iv.length];
        System.arraycopy(encryptedData, iv.length, encryptedBytes, 0, encryptedBytes.length);

        System.out.println("Decrypt encrypted bytes: " + Base64.getEncoder().encodeToString(encryptedBytes));

        // Hash the private key to ensure it is 256 bits
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] key = messageDigest.digest(privateKey.getBytes());

        System.out.println("Decrypt key: " + Base64.getEncoder().encodeToString(key));

        // Create AES key specification
        SecretKeySpec secretKey = new SecretKeySpec(key, "AES");

        // Initialize the cipher for decryption
        Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);

        // Perform the decryption
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);

        // Convert the decrypted bytes to a string
        return new String(decryptedBytes, "UTF-8");
    }
}
