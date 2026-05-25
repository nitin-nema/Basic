package demo;

import java.util.Optional;

public class OptionalDemo {

    public static void main(String[] args) {

        String email = null;

        Optional<String> optionalEmail =
                Optional.ofNullable(email);

        System.out.println(
                optionalEmail.orElse("Default Email")
        );
    }
}