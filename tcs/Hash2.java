import java.util.*;
public class Hash2 {
  public static void UnionArray(int arr1[], int arr2[]){
    HashSet <Integer> set=new HashSet<>();
    for (int i=0;i<arr1.length;i++){
        set.add(arr1[i]);
    }    
    for (int j=0;j<arr2.length;j++){
        set.add(arr2[j]);
    }  
    System.out.println(set);
    System.out.println(set.size());
  }
    public static void main(String[] args) {
    int arr1[]={7,3,9,1};
    int arr2[]={6,3,9,2,9,4};
    UnionArray(arr1, arr2);
  }  
}
