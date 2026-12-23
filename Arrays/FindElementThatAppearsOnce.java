//Given an integer array where every element appears exactly twice except one element,
//find the element that appears only once
package Arrays;

public class FindElementThatAppearsOnce {
    public static int singleNumber(int[] arr){
        if(arr == null || arr.length == 0) return -1;
        int result = 0;
        for(int i : arr) result ^= i;
        return result;
    }

    public static void main(String[] args){
        int[] arr = {4, 1, 2, 1, 2};
        System.out.println("Single element: " + singleNumber(arr));
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)