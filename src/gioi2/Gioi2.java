package gioi2;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Gioi2 {
    public static void main(String[] args) {
        List<User> users =  new ArrayList<>();
        users.add(new User("trang", "1234"));
        users.add(new User("nlinh", "1234"));
        users.add(new User("ppanh", "1234"));
        users.add(new User("plinh", "1234"));
        users.add(new User("quynh", "1234"));

        users.forEach(System.out::println);
        users.stream()
                .map(User::getUsername)
                .forEach(System.out::println);

        Supplier<User> supplier = User::new;
        User u = supplier.get();
        System.out.println(u);
    }
}
