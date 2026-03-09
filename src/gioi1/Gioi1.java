package gioi1;

public class Gioi1 {
    public static void main(String[] args) {
        String pass = "123456";
        String encrypted = IAuthenticatable.encrypt(pass);
        System.out.println(encrypted);

    }
}
