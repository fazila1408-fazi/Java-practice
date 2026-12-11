
import java.util.*;
public class Reversethedigits {
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        int n = input.nextInt();
        int rev=0,rem=0;
        while(n!=0){
            rem=n%10;
            rev=(rev*10)+rem;
            n=n/10;
        }
        System.out.print(rev);
    }
}
/*another while(n!=0){
digit=n%10;
System.out.print(digit);
n=n/10;
}
*/