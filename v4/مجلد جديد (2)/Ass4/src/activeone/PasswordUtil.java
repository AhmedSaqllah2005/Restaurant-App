package activeone;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;


public class PasswordUtil {
 
    public static String encryptMD5(String password) {
        //اعملت عملية التشفير مع اللوب والاضفات واهم اشي 
        // فعلت الارقام العشوائية من صفر ل 
        //5000
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString(); 
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
    public  static int generateRandomId() {
    return (int) (Math.random() * 5000); 
}
}


