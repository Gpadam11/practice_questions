import java.util.Scanner;

public class p9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter rows and columns");
        int n = in.nextInt();
        int count = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k < 2 * n; k++) {
                if (i == 1) {
                    System.out.print("*");
                    break;
                } else if (i == n) {
                    System.out.print("*");
                } else {
                    System.out.print("*");
                    for (int s = 1; s <= count; s++) {

                        System.out.print("_");

                    }
                    System.out.print("*");
                    count += 2;
                    break;
                }

            }
            System.out.println();
        }
    }
}

// pattern:
// *
// *_*
// *___*
// *_____*
// *_______*
// *_________*
// *************