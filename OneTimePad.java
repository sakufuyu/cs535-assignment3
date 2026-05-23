public class OneTimePad {
    public static void main (Stringp[] args) {

        String plaintext =  "My name is Fuyuki Kobayashi";
        String key =        "AB CDEF GH IJKLMN OPQRSTUVW";

        String encryptedText = encrypt(plaintext, key);
    }
}