import java.util.Scanner;

public class knapsack {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("enter the number of items");
        int n=in.nextInt();
        System.out.println("enter the capacity");
        int capacity=in.nextInt();
        int val[]=new int[n];
        int wt[]=new int [n];

        for (int i=0; i<n;i++)val[i] = in.nextInt();
        for (int i = 0; i < n; i++) wt[i] = in.nextInt();
        int dt[][]=new int [n+1][capacity+1];
        for(int i=1; i<=n;i++){
            for (int j=1;j<=capacity;j++){
                if(wt[i-1]<=j){
                dt[i][j]=Math.max(val[i-1]+dt[i-1][j-wt[i-1]], dt[i-1][j]);
                }
                else{dt[i][j]=dt[i-1][j];}
            }
        }
    System.out.println(dt[n][capacity]);
}
}