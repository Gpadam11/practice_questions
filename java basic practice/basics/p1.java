package basics;
import java.util.*;
public class p1 {
    public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    int i;
    System.out.println( "Enter the size of the array:");
    int n=in.nextInt();
    int arr[]=new int[n];
    System.out.println("Enter the elements of the array:");
    for (i=0;i<n;i++){  
        arr[i]=in.nextInt();
    }

        for(i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        System.out.println("Enter the element for which position is to be found:");
        int x=in.nextInt();
        for(i=0;i<n;i++){
            if(arr[i]==x){
                System.out.println("The position of the element is:"+i);
                break;
            }
        }
}

}
