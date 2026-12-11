import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();
        for(int r=5;r>=1;r--)
        {
            for(int c=r;c>=1;c--){
                System.out.print("* ");
            }
            System.out.println();

        }
    }
}