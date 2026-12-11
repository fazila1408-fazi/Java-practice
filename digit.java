
import java.util.*;
public class digit {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int count=0,digit=0;
        if(n==0){
           count=1; 
        }
        else{
            while(n>0){//for negative  values while(n!=0)
                digit=n%10;
                count++;
                n=n/10;
        }   }
        System.out.print(count);
    }   
}
