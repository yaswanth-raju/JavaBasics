package java8.streams;

import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class IntStreamFuncions {
    public static void main(String[] args) {
        IntStream.rangeClosed(1,10).forEach(System.out::println);
        
    }
}
