package gioi1;

import java.security.MessageDigest;

@FunctionalInterface
public interface IAuthenticatable {
    void getPassword();

    default boolean isAuthenticated(String password) {
        return password.isBlank();
    }

    static String encrypt(String rawPassword){
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(rawPassword.getBytes());

            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                String s = Integer.toHexString(0xff & b);
                if (s.length() == 1) hex.append('0');
                hex.append(s);
            }
            return hex.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
