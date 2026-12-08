package InterviewPrograms.stringProblems;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ExtractDuplicatesFromStringArrayTakeWhiljava9 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("abbca", "abbaa", "abbo");

        String prefix = IntStream.range(0,
                        list.stream()
                                .mapToInt(String::length)
                                .min()
                                .orElse(0))
                .takeWhile(i ->
                        list.stream()
                                .map(s -> s.charAt(i))
                                .distinct()
                                .count() == 1)
                .mapToObj(i -> String.valueOf(list.get(0).charAt(i)))
                .collect(Collectors.joining());

        System.out.println(prefix);
    }

}
