//Given an integer array, reverse its elements in place(without creating another array)
//Two Pointers approach
package Arrays;

public class ReverseAnArray {
    public static void reverseArray(int[] arr){
        int left = 0;
        int right = arr.length - 1;
        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args){
        int[] arr = {10, 25, 7, 40, 15};
        reverseArray(arr);
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)