package demo;

import java.util.*;
import java.util.stream.Collectors;

public class StreamMapDemo {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(2, 5, 3, 8);

        List<Integer> result =
                numbers.stream()

                        .map(n -> n * n)

                        .sorted()

                        .collect(Collectors.toList());

        System.out.println(result);
    }
}