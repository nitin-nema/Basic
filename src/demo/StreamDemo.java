package demo;

import java.util.*;
import java.util.stream.Collectors;

public class StreamDemo {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 15, 20, 25, 30);

        List<Integer> evenNumbers =
                numbers.stream() // create a stream

                        .filter(n -> n % 2 == 0)  //intermnidate operation

                        .collect(Collectors.toList());  //terminal operation

        System.out.println(evenNumbers);
    }
}