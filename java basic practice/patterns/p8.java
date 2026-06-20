import java.util.Scanner;

public class p8 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter rows and columns");
        int r=in.nextInt();
        for(int i=1;i<=r;i++){
            for(int j=1;j<=i;j++)
            if(i==j || i==1 || j==1||i==r){
                System.out.print("*");
            }
            else{
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

// pattern:
// *
// **
// * *
// *  *
// *****