package java8.compute;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
//Count characters
public class ComputeVsIfabsent {
    public static void main(String[] args) {
        Map<Character, Integer> countMap = new HashMap<>();
        String str = "ihatetrump";
        for (char ch : str.toCharArray()) {
            countMap.compute(ch, (che,count) -> count == null ? 1 : count + 1);
        }

        Map<Character, Integer> countMap2 = new HashMap<>();
        String str2 = "ihatetrump";
        for (char ch : str2.toCharArray()) {
            countMap2.merge(ch,1,Integer::sum);
        }
        System.out.println(countMap2);


    }
}
