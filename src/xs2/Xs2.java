package xs2;

public class Xs2 {
    public static void main(String[] args) {
        User user = new User("trang", "1234");

        UserProcessor processor = UserUtils::convertToUpperCase;

        String result = processor.process(user);

        System.out.println(result);

    }
}
