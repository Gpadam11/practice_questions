import java.util.*;
public class number {
    public static int palindrome(int i){
        int r, d=0;
        int n=i;
        while(n>0){
            r=n%10;
            d=d*10+r;
            n=n/10;
        }
        if(i==d){
        return 0;
        }
        else return RepeatedDigits(i);
    }
    public static int RepeatedDigits(int i){
        // Implementation for checking repeated digits using array
        //int[] count = new int[10];              // Array to count occurrences of digits
        // while (i > 0) {                       //
        //     int digit = i % 10;              // Get the last digit
        //     count[digit]++;                 // Increment the count for this digit
        //     if (count[digit] > 1) {        //
        //         return 0;                 // If any digit is repeated, return 0
        //     }                            //
        //     i /= 10;                    // Remove the last digit
        // }

        //this both has a time complexity of O(n) where n is the number of digits in the number, and a space complexity of O(1) since the count array/set can only contain counts for digits from 0 to 9.

        //using HashSet to check for repeated digits
        HashSet<Integer> set = new HashSet<>();
        while (i > 0) {
            int digit = i % 10;                 // Get the last digit
            if (set.contains(digit)) {         //
                return 0;                     // If any digit is repeated, return 0
            }                                //
            set.add(digit);                 // Add the digit to the set
            i /= 10;                       // Remove the last digit
        }

        return 1;                       // If no digits are repeated, return 1
    }
   public static void main(String[] args) {
    Scanner in = new Scanner (System.in);
    int i;
    System.out.println("Enter the range");
    int m= in.nextInt();
    int n= in.nextInt();
    for (i=m; i<=n; i++){
        if (i%7==0){
            if(palindrome(i)==0)
                continue;
            else
               System.out.println(i);
        }
        else{
            continue;
        }
    }

   } 
}
