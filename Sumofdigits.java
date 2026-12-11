import java.util.*;
public class Sumofdigits {
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        int n = input.nextInt();
        int s=0,digit=0;
        while(n!=0){
            digit=n%10;
            s=s+digit;
            n=n/10;
        }
        System.out.print(s);
    }
}
