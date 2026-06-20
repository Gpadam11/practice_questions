import java.util.*;
public class number2 {
    // Method to check if a number is a palindrome and has no repeated digits
    public static int isValid(int i){
        int digit, d=0;
        int n=i; 
        int[] count = new int[10];  
        while(n>0){
            digit=n%10;
            count [digit]++;
            if(count[digit]>1){
                return 0; 
            }
            d=d*10+digit;
            n=n/10;
        }
        return (i==d) ? 0 : 1;
    }
   
   public static void main(String[] args) {
    Scanner in = new Scanner (System.in);
    int i;
    System.out.println("Enter the range");
    int m= in.nextInt();
    int n= in.nextInt();
    for (i=m; i<=n; i++){
        if (i%7==0){
            if(isValid(i)==0)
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
