package kha2;

public class Kha2 {

    public static void main(String[] args) {
        PasswordValidator passwordValidator = (pass) -> pass.equals("12345678");

        System.out.println(passwordValidator.idValid("12345678"));
        System.out.println(passwordValidator.idValid("1234"));
    }
}
