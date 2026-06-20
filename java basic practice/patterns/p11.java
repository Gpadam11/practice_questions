import java.util.Scanner;

public class p11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter value of n");
        int n = in.nextInt();
        // part 1
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }
            for (int m=1;m<=i;m++){
                System.out.print("*");
            }

            System.out.println();
        }

        // part 2
        for (int i = 0; i <n; i++) {
            for (int k = 1; k <= n - i; k++) {
                System.out.print("*");
            }
            
            for(int k=1;k<=2*i;k++){
                System.out.print(" ");
            }
            for (int m=1;m<=n-i;m++){
                System.out.print("*");
            }
            System.out.println();
        }
        }
}

// pattern:
// *      *
// **    **
// ***  ***
// ********
// ********
// ***  ***
// **    **
// *      *