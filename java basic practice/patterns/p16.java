public class p16 {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                
                System.out.print(" ");
            }
            for (int k=1;k<i;k++){
                System.out.print(k);
            }
            for (int m=0;m<i;m++){
                System.out.print(i-m);
            }
            System.out.println();
        }
    }    
}

// pattern:
//     1
//    121
//   12321
//  1234321
// 123454321
