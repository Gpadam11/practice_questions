public class p18 {
    public static void main(String[] args) {
        int n=4; char temp;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                
                System.out.print(" ");
            }
            for (int k=1;k<i;k++){
                temp=(char)(k+64);
                System.out.print(temp);
            }
            for (int m=0;m<i;m++){
                 temp=(char)(64+i-m);
                 
                System.out.print(temp);
            }
            System.out.println();
        }
    }    
}

// pattern:
//    A
//   ABA
//  ABCBA
// ABCDCBA
