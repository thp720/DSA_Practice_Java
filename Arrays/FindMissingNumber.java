//Given an array containing n distinct numbers from range 0 to n, find the missing number
package Arrays;

public class FindMissingNumber {
    public static int missingNumber(int[] arr){
        if(arr == null || arr.length == 0){
            return -1;
        }
        int n = arr.length;
        long sum =(long) n * (n + 1) / 2;
        long actualSum = 0;
        for(int i : arr) actualSum += i;
        return (int)(sum - actualSum);
    }

    public static void main(String[] args){
        int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println("Missing number: " + missingNumber(arr));
    }

    //Another approach using XOR to avoid sum overflow
    public static int missingNumberXOR(int[] arr){
        if(arr == null || arr.length == 0) return -1;
        int n = arr.length;
        int xor = 0;
        for(int i = 0; i <= n; i++) xor ^= i;
        for(int i : arr) xor ^= i;
        return xor;
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)