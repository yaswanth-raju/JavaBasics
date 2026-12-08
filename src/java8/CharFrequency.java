package java8;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharFrequency {
    public static void main(String[] args) {
        String str="iamgroot";

        Map<Character, Long> val = str.chars().mapToObj(o->(char)o).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(val);
        //repeated characters print
        val.entrySet().stream()
                .filter((entry)->entry.getValue()>1).forEach(System.out::println);

        Map<Character,Integer> countwithmerge =new HashMap<>();
        for(char ch:str.toCharArray()) {
            countwithmerge .merge(ch, 1, Integer::sum);
        }
        System.out.println(countwithmerge);

    }
}
