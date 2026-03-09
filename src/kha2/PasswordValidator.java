package kha2;

@FunctionalInterface
public interface PasswordValidator {
    boolean idValid(String password);
}
