
import java.util.*;

public class MoveZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int count = 0; // Pointer for non-zero elements
        
        // Traverse and shift non-zero elements forward
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[count++] = arr[i];
            }
        }

        // Fill remaining spaces with zeros
        while (count < n) {
            arr[count++] = 0;
        }

        // Print result
        for (int i : arr) System.out.print(i + " ");
    }
}
