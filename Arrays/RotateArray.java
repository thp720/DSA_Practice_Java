//Given an integer array and number k, rotate the array to right by k positions
package Arrays;

public class RotateArray {
    public static void rotateRight(int[] arr, int k){
        if (arr == null || arr.length == 0 || k <= 0){
            return;
        }
        k = k % arr.length; //When k is greater that arr.length
        if(k == 0) return; //No rotation if k is 0 or multiple of arr.length
        reverse(arr, 0, arr.length - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, arr.length - 1);
    }

    public static void reverse(int[] arr, int left, int right){
        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
        rotateRight(arr, k);
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)
// Why O(n)?
// - Reverse entire array: O(n)
// - Reverse first k elements: O(k)
// - Reverse remaining elements: O(n-k)
// Total: O(n) + O(k) + O(n-k) = O(2n) = O(n)