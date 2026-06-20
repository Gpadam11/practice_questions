import java.util.Scanner;

public class p5 {
public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println("Enter no. of rows and columns");
    int r=in.nextInt();
    //int c=in.nextInt();
    for(int i=1;i<=r;i++){
        for(int j=r;j>=i;j--){
            System.out.print("*");
        }
        
        System.out.println();
    }
}    
}

// pattern:
// *****
// ****
// ***
// **
// *