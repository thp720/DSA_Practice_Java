//Given an integer array and an integer target, return indices of the two numbers such that their sum is equal to target
//Using HashMap
//Returns only the first pair of indices found
package Arrays;

import java.util.HashMap;

public class TwoSum {
    public static int[] twoSum(int[] arr, int target){
        if(arr == null || arr.length < 2) return new int[]{};
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i =0; i < arr.length; i++){
            int complement = target - arr[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement), i};
            }
            map.put(arr[i], i);
        }
        return new int[]{};
    }

    public static void main(String[] args){
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        int[] result = twoSum(arr, target);
        if(result.length == 2){
            System.out.println("Indices of the two numbers: " + result[0] + ", " + result[1]);
        } else {
            System.out.println("No two numbers found that add up to the target.");
        }
    }
}

//Time Complexity: O(n)
//Space Complexity: O(n)