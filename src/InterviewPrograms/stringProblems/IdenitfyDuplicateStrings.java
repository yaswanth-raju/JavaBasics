package InterviewPrograms.stringProblems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class IdenitfyDuplicateStrings {
    public static void main(String[] args) {
        IdenitfyDuplicateStrings obj=new IdenitfyDuplicateStrings();
        obj.duplicates();
    }
    void duplicates() {
        List<String> strList= Arrays.asList("ram","Ram","Rajesh","rajesh","Kumar");
        Map<String, List<String>> rest = strList.stream().collect(Collectors.groupingBy(String::toLowerCase));
        System.out.println(rest);
    }
}
