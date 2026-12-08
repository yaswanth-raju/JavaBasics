package InterviewPrograms.stringProblems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ExtractDuplicatesFromStringArray {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("abbca", "abbaa", "abbo");

        int minLen = list.stream()
                .mapToInt(String::length)
                .min()
                .orElse(0);

        String prefix2 = IntStream.range(0, minLen)
                .filter(i ->
                        list.stream()
                                .map(s -> s.charAt(i))
                                .distinct()
                                .count() == 1)
                .mapToObj(i -> String.valueOf(list.get(0).charAt(i)))
                .collect(Collectors.joining());

        System.out.println(prefix2);


        String prefix = list.stream().reduce((s1, s2) -> {
            int i = 0;
            while (i < Math.min(s1.length(), s2.length())
                    && s1.charAt(i) == s2.charAt(i)) {
                i++;
            }
            return s1.substring(0, i);
        }).orElse("");

        System.out.println(prefix);

        System.out.println(IntStream.of(1,3,4,5)
                .reduce((a,b)->a+b).getAsInt());
    }

}
