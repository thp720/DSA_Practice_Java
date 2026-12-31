//Given an integer array, find the element that appears more than n/2 times, where n is the length of the array
//A majority element is guaranteed to exist in the array
package Arrays;

import java.util.HashMap;

public class MajorityElement {
    public static int majorityElement(int[] arr){
        if(arr == null || arr.length == 0) return -1;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int a : arr){
            map.put(a, map.getOrDefault(a, 0) + 1);
            if(map.get(a) > arr.length / 2) return a;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {3, 3, 2, 3, 2, 1};
        System.out.println(majorityElement(arr));
    }

    //Boyer-Moore Voting Algorithm
    //Time Complexity: O(n)
    //Space Complexity: O(1)
    public static int majorityElementBoyerMoore(int[] arr) {
        int candidate = 0;
        int count = 0;
        for(int a : arr){
            if(count == 0) candidate = a;
            if(a == candidate) count++;
            else count--;
        }
        return candidate;
    }
}

//Time Complexity: O(n)
//Space Complexity: O(n)