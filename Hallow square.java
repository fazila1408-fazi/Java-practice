import java.util.*;

public class Pattern {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        for(int r=1;r<=n;r++){
            for( int c=1;c<=n;c++){
                if(r==1 || r==n || c==1 || c==n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        input.close();
    }
}
