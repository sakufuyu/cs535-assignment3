import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;

public class L7Security {
    public static void main (String[] args) throws Exception {
        String message = "My credit card number is: 1234-5678-91011";

        // 1. Create secret key of AES
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        SecretKey secretKey = keyGenerator.generateKey();

        // 2. Encryption
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte [] encryptedBytes = cipher.doFinal(message.getBytes());

        // 3. Convert the encrypted texts into a readable string
        String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);

        // 4. Decrypt
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte [] decryptedBytes = cipher.doFinal(encryptedBytes);
        String decryptedText = new String(decryptedBytes);

        // 5. Output results
        System.out.println();
        System.out.println("Original message is:  " + message);
        System.out.println("Encrypted message is: " + encryptedText);
        System.out.println("Decrypted message is: " + decryptedText);
        System.out.println();
    }
}