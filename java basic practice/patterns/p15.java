public class p15 {
    public static void main(String[] args) {
        int n=5,c=n;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                char ans=(char)(65+c-j); 
                
                System.out.print(ans+" ");
               
            }
            System.out.println();
        }
    }    
}

// pattern:
// E 
// E D 
// E D C 
// E D C B 
// E D C B A 
