package Advance_javaQuestion;

import java.util.stream.Stream;

public class MapToUppercase {
    public static void main(String[] args) {

        // Given Stream of strings
        Stream<String> names = Stream.of("aBc", "d", "ef");

        // Convert each string to uppercase using map()
        names
            .map(String::toUpperCase)
            .forEach(System.out::println);
    }
}
