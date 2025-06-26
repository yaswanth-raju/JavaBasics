package java17;

public class PatternMatchingSwitch {
    //jep 406 not allowed for premitives
    public static void main(String[] args) {
        int abc=234;
        System.out.println(getObjectType(abc));
    }
    static String getObjectType(Object obj){
        switch (obj){
            case Short i -> {
                return  "Short";
            }
            case Integer i -> {
                return  "Integer";
            }
            case  Double d->{
                return  "double";
            }
            default -> {
                return  "unknown";
            }
        }
    }
}
