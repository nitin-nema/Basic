package demo;

interface Calculator {

    int operation(int a, int b);
}

public class LambdaCalculator {

    public static void main(String[] args) {

        Calculator add =
                (a, b) -> a + b;

        Calculator multiply =
                (a, b) -> a * b;

        System.out.println(add.operation(10, 20));

        System.out.println(multiply.operation(5, 6));
    }
}