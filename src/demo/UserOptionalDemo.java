package demo;

import java.util.Optional;

class User {

    String mobile;

    User(String mobile) {
        this.mobile = mobile;
    }

    public String getMobile() {
        return mobile;
    }
}

public class UserOptionalDemo {

    public static void main(String[] args) {

        User user = new User(null);

        String mobile = Optional.ofNullable(user.getMobile())

                .orElse("Mobile Not Available");

        System.out.println(mobile);
    }
}