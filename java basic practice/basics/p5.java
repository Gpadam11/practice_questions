import java.util.*;
public class p5 {
    public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    System.out.println( "Enter the number of rows and columns:");
    int r=in.nextInt();
    int c=in.nextInt();
    int arr[][]=new int[r][c];
    System.out.println("Enter the elements of the array:");
    for (int i=0;i<r;i++){  
        for(int j=0;j<c;j++){
            arr[i][j]=in.nextInt();
        }
    }

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}3
