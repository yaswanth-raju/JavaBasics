package InterviewPrograms.stringProblems;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CommonCharacters {
    public static void main(String[] args) {
        Function<Integer,String> integerToString= (i)->String.valueOf( (char) i.intValue());
        String str="iammonster";

        System.out.println(str.chars().distinct().boxed().map(integerToString)
                .collect(Collectors.joining()));    //print duplicates from string

        System.out.println(str.chars().distinct().mapToObj(i->String.valueOf( (char) i))
                .collect(Collectors.joining())); //remove duplicates from string

        //remove duplicates completely from string
        System.out.println(
                str.chars().boxed().map(integerToString)
                        .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                            .entrySet()
                                .stream().filter((set)->set.getValue()==1)
                                    .map(Map.Entry::getKey).collect(Collectors.joining()));


        System.out.println(str.chars().boxed().map(integerToString)
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(enty->enty.getValue()>1)
                .map(Map.Entry::getKey).collect(Collectors.joining()));
    }
}
