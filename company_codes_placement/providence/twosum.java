import java.util.*;
class twosum {
    public int[] twoSum(int[] nums, int target) {
         HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.size(); i++) {
            int complement = target - nums.get(i);
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            map.put(nums.get(i), i);
        }

        return new int[] {}; // no solution
    
    }
public static void main(String args[]){
    Scanner in=new Scanner (System.in);
    ArrayList<Integer> nums=new ArrayList<>();
    System.out.println("nums=");
    while (true){
        int numbers=in.nextInt();
        if(numbers==-1){
            break;
        }
        nums.add(numbers);
    }
    System.out.println("target=");
    int target=in.nextInt();
   // int nums[]=new int []
   int []result=twoSum(nums,target);
   System.out.println(result[0] + ", " + result[1]);
}
}