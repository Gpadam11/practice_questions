import java.util.Scanner;

public class p10 {
public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter value of n");
    int n=in.nextInt();

// pattern:
//     *
//    ***
//   *****
//  *******
// *********

    for(int i=1;i<n;i++){
        for(int j=n;j>i;j--) //or for(int j=1;j<=n-i;j++)
        {
            System.out.print(" ");
        }
        for (int k=1;k<i*2;k++){
            System.out.print("*");
        }
        System.out.println();
    }

//---------------------------------------

//  pattern:
// *******
//  *****
//   ***
//    *
    for(int i=1;i<=n;i++){
        int count=0;
        for(int j=1;j<=i-1;j++){
            System.out.print(" ");
            count++;
        }
        for(int k=1;k<=2*n-i-count;k++){
            System.out.print("*");
        }
        System.out.println();
    }
}    
}

// diamond pattern:
//    *
//   ***
//  *****
// *******
//  *****
//   ***
//    *