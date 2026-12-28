//Given a binary array containing only 0s and 1s, find the maximum number of consecutive 1s
package Arrays;

public class MaximumConsecutiveOnes {
    public static int findMaxConsecutiveOnes(int[] arr){
        if(arr == null || arr.length == 0) return 0;
        int count = 0, maxCount = 0;
        for(int i : arr){
            if(i == 1){
                count++;
                if(count > maxCount) maxCount = count;
            }
            else count = 0;
        }
        return maxCount;
    }

    public static void main(String[] args){
        int[] arr = {1, 1, 0, 1, 1, 1};
        System.out.println("Maximum consecutive ones: " + findMaxConsecutiveOnes(arr));
    }
}

//Time Complexity : O(n)
//Space Complexity : O(1)