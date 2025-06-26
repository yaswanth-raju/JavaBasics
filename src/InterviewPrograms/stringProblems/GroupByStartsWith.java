package InterviewPrograms.stringProblems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupByStartsWith {
    public static void main(String[] args) {
        String str="Hello i am raghavendra rao";
        Map<String, List<String>> map =Arrays.stream(str.split(" ")).collect(Collectors.groupingBy(item ->
                    item.startsWith("r") ? "starts with w":"not starts with w"
                ));
        System.out.println("map "+map);
//        Function.identity()
    }
}
