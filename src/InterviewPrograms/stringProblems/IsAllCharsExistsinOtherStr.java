package InterviewPrograms.stringProblems;

import java.util.*;
import java.util.stream.Collectors;

public class IsAllCharsExistsinOtherStr {
    public static void main(String[] args) {
        try {
            String str1="dog";
            List<String> str1arr = Arrays.asList(str1.split(""));
            String str2="good";
            List<String> str2Arr = Arrays.asList(str2.split(""));
            System.out.println(str1arr.containsAll(str2Arr));
            str1arr.stream().collect(Collectors.toList());
            str1.toCharArray();

        } catch (Exception ex) {

        }

    }
        public static void charMatch() {
            String str1 = "dog";
            String str2 = "good";

            boolean allFound = str1.chars()
                    .mapToObj(c -> (char) c)
                    .allMatch(ch -> str2.indexOf(ch) != -1);

            System.out.println("All characters of str1 found in str2? " + allFound);
        }

}
