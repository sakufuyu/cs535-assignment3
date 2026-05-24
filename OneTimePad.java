import java.util.Base64;

public class OneTimePad {
    public static void main (String[] args) {

        // Prepare text and key that must be at least as long as the plaintext
        // for one time-pad encryption.
        String plaintext =  "MY NAME IS UNKNOWN";
        String key =        "ABCDEFGHIJKLMNOPQR";

        // Convert the plaintext and key to byte arrays so each byte can be XORed.
        byte[] plaintextByte = plaintext.getBytes();
        byte[] keyByte = key.getBytes();

        byte[] encryptedByte = encrypt(plaintextByte, keyByte);
        byte[] decryptedByte = decrypt(encryptedByte, keyByte);

        // Base64 is used to print encrypted bytes as readable text.
        String encryptedText = Base64.getEncoder().encodeToString(encryptedByte);
        String keyText = Base64.getEncoder().encodeToString(keyByte);
        String decryptedText = new String(decryptedByte);

        // Output results.
        System.out.println();
        System.out.println("Plaintext is:      " + plaintext);
        System.out.println("Key is:            " + key);
        System.out.println("KeyText is:        " + keyText);
        System.out.println("Encrypted Text is: " + encryptedText);
        System.out.println("Decrypted Text is: " + decryptedText);
        System.out.println();
    }

    public static byte[] encrypt(byte[] plaintext, byte[] key) {
        byte[] encrypted = new byte[plaintext.length];

        // XOR each plaintext byte with the corresponding key byte.
        for (int i = 0; i < plaintext.length; i++) {
            encrypted[i] = (byte) (plaintext[i] ^ key[i]);
        }

        return encrypted;
    }

    public static byte[] decrypt(byte[] encrypted, byte[] key) {
        byte[] decrypted = new byte[encrypted.length];

        // XORing again with the same key restores the original plaintext byte.
        for (int i = 0; i < encrypted.length; i++) {
            decrypted[i] = (byte) (encrypted[i] ^ key[i]);
        }

        return decrypted;
    }
}