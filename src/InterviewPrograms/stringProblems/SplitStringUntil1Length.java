package InterviewPrograms.stringProblems;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SplitStringUntil1Length {
    //Reduce string into multiple strings until last string length should became 1
    //Ex: RajaKumar -->Even length
    //Ex: RajakKumar-->Odd length
    // Steps: RajaKumar = Raja--K--umar
    //                     / \   / \
    //                  Ra   ja um ar
    //                  /\   /\  /\ /\
    //                  R a  j a u m a r
    // Final string should as above Rajaumar


        static void split(String str) {

            if (str.length() <= 2) {
                System.out.println(str);
                return;
            }

            int mid = str.length() / 2;

            if (str.length() % 2 == 0) {

                String left = str.substring(0, mid);
                String right = str.substring(mid);

                System.out.println(left + " | " + right);

                split(left);
                split(right);

            } else {

                String left = str.substring(0, mid);
                String right = str.substring(mid + 1);

                System.out.println(left + " | "
                        + str.charAt(mid)
                        + " | "
                        + right);

                split(left);
                split(right);
            }
        }

        public static void main(String[] args) {

            split("Rajakumari");
        }

}
