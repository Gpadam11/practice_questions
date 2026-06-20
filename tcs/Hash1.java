// this program is to find majority 

import java.util.*;
public class Hash1 {
    public static void majorityElement(int nums[])
    {
        HashMap<Integer,Integer> map= new HashMap<>();
        int n=nums.length;
        for (int i=0;i<n;i++){
            if (map.containsKey(nums[i])){
                map.put(nums[i], map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],    1);}
        }
        for (int key:map.keySet()){
            System.out.print(key);
            System.out.println(map.get(key));
            // if(map.get(key)>n/3){
            //     System.out.println(key);
            // }
        }
    }


    public static void main(String[] args) {
       int nums[]={5,3,5,5,1,3,1,5,1}; 
       majorityElement(nums);
    }
}
