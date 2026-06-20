import java.util.*;
public class p3 {
    public static void main(String[] args) {
    Scanner in=new Scanner(System.in);
    int i;
    //reverse the sentence string
    System.out.println( "Enter the sentence:");
    String str=in.nextLine();
    int l=str.length();
    String rev="";
    for(i=l-1;i>=0;i--){
        rev=rev+str.charAt(i);
    }
    System.out.println("The reversed sentence is:"+rev);
}
}