package java11;

public class LoopControlStatments {
    public static void main(String[] args) {
        loop1:
        for (int i=0;i<10;i++){
            for (int j=0;j<5;j++){
                System.out.println(i+"-"+j);
                if(i==2){
                    break loop1;
                }
            }
        }
    }
}
