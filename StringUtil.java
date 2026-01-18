
import java.security.MessageDigest;

// Utility class for hashing strings using SHA-256.

public class StringUtil {
/* 
      Apply SHA-256 and return the result as a hex string.
      @param input The string to hash.
      @return A hexadecimal string representing the hash.
 */ 
    public static String applySha256(String input) {
        try {
            // Create a SHA-256 digest
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes("UTF-8"));
            
            // Convert byte array to hex string
            StringBuffer hexString = new StringBuffer();
            for (int i = 0; i < hash.length; i++) {
                String hex = Integer.toHexString(0xff & hash[i]);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
