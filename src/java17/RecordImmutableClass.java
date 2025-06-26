package java17;

public class RecordImmutableClass {
    record User(String name,Integer age){}


    public static void main(String[] args) {
        User user=new User("Raja",25);

        System.out.println(user);
    }


}
