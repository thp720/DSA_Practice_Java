//Given an integer array, find the contiguous subarray with the largest sum and return that sum
package Arrays;

public class MaximumSubArraySum {
    public static int maxSubArray(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        int maxSum = arr[0];
        int currentSum = arr[0];
        for(int i = 1; i <arr.length; i++){
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr = {-5, -2, -8, -3};
        int maxSum = maxSubArray(arr);
        System.out.println("Maximum subarray sum: " + maxSum);
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)