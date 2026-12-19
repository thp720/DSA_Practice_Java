//Given an integer array, rotate the array to the left by k positions
package Arrays;

public class RotateArrayLeftByk {
    public static void rotateLeft(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k <= 0){
            return;
        }
        k = k % arr.length; //When k is greater that arr.length
        if(k == 0) return; //No rotation if k is 0 or multiple of arr.length
        reverse(arr, 0, k - 1);
        reverse(arr, k, arr.length - 1);
        reverse(arr, 0, arr.length - 1);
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
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int k = 4;
        rotateLeft(arr, k);
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)