import java.util.Scanner;

public class p7 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter rows and columns");
        int r=in.nextInt();
        int c=in.nextInt();
        for(int i=1;i<=r;i++){
            for(int j=1;j<=c;j++)
            if(i==1 || i==r || j==1 ||j==c){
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
// ******
// *    *
// *    *
// ******