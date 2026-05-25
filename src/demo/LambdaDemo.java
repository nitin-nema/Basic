package demo;

interface Greeting {

    void sayHello(String name); //parameter
}

public class LambdaDemo {

    public static void main(String[] args) {

        Greeting greet =
                (name) -> System.out.println("Hello " + name);

        greet.sayHello("Rahul"); //arguments
    }
}