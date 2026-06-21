//intersection of 2 arrays using hashset

import java.util.*;
public class Hash3{
    public static int IntersectArray(int arr1[], int arr2[]){
        HashSet<Integer> set= new HashSet<>();
        for (int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }
     int count=0;
        for (int j=0;j<arr2.length;j++){
            if (set.contains(arr2[j])){
                System.out.println(arr2[j]);
                count++;
                set.remove(arr2[j]);
                
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int arr1[]={7,3,9,6};
        int arr2[]={6,3,9,2,6,9,4};
        System.out.println("Count="+IntersectArray(arr1, arr2));;

  }
}