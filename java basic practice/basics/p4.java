import java.util.*;
public class p4 {
    public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    int i;
    System.out.println( "Enter the number:");
    int n=in.nextInt();
    String str=Integer.toString(n);
    int l=str.length();
    String rev="";
    for(i=l-1;i>=0;i--){
        rev=rev+str.charAt(i);
    }
    int revnum=Integer.parseInt(rev);
    revnum=revnum+10;
    System.out.println("The reversed sentence is:"+(rev+3)); 
    System.out.println("The reversed number is:"+revnum+2);
}
}