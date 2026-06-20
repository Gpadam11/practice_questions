import java.util.*;
public class p2 {
    public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    int i;
    System.out.println( "Enter the size of the array:");
    int n=in.nextInt();
    String arr[]=new String[n];
    System.out.println("Enter the elements of the array:");
    for (i=0;i<n;i++){  
        arr[i]=in.next();
    }
 System.out.println("\n");
        for(i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        System.out.println("Enter the element for which position is to be found:");
        String x=in.next();
        for(i=0;i<n;i++){
            if(arr[i].equals(x)){
                System.out.println("The position of the element is:"+i);
                break;
            }
        }
}

}
