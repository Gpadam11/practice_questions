import java.util.Scanner;

public class p4 {
public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter no. of rows and columns");
    int r=in.nextInt();
    //int c=in.nextInt();
    for(int i=1;i<=r;i++){
        for(int j=r;j>i;j--){
            System.out.print(" ");
        }
        for(int k=1;k<=r;k++){
            System.out.print("*");
        }
        System.out.println();
    }
}    
}

// pattern:
//     *****
//    *****
//   *****
//  *****
// *****