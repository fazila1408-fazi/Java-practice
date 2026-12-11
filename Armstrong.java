import java.util.*;

public class Armstrong {
    public static void main(String[] args){
        Scanner input=new Scanner (System.in);
        int n=input.nextInt();
        double c=0,d=0;
        double og=n,s=0;
        if(n==0){
            c=1;
        }
        else{
            while(n>0){
                n/=10;
                c++;
            }
        }
        while(og>0){
            d=og%10;
            s=s+Math.pow(d,c);
            og/=10;
        }
        if(n==s){
            System.out.print("It is a Armstrong number");
        }
        else{
            System.out.print("Not amArmstrong number");
        }
    }
}  