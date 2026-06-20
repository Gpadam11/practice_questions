public class p14 {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            for(int j=0;j<i;j++){
                char ans=(char)(j+65); 
                // //for small alphabets j+97
                //char ans=(char)('A'+j);
                System.out.print(ans+" ");
               
            }
            System.out.println();
        }
    }    
}

// pattern:
// A 
// A B 
// A B C 
// A B C D 
// A B C D E 
