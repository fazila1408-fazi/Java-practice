import java.util.*;
public class Palindrome{
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        int n = input.nextInt();
        int rev=0,rem=0;
        int a=n;
        while(n!=0){
            rem=n%10;
            rev=(rev*10)+rem;
            n=n/10;
        }
       
        if(a==rev){
            System.out.print(a+" Palindrome");
        }
        else{
            System.out.print(a+" Not A Palindrome");
        }
    }
}