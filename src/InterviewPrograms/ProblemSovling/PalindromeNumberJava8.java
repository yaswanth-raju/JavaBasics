package InterviewPrograms.ProblemSovling;

import java.util.stream.IntStream;

//A Palindromic number is a number (such as 16461) that
// remains the same when its digits are reversed.
public class PalindromeNumberJava8 {
 public static void main(String[] args) {
  System.out.println(" Is Palindrome No : " + isPalindromeNumberByJava8(16461));
 }

 private static boolean isPalindromeNumberByJava8(int n) {
  String value = String.valueOf(n);
  int len = value.length();
     return IntStream.range(0, len / 2)
    .allMatch(index -> value.charAt(index) == value.charAt(len - index - 1));
 }
}