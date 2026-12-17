//Given an integer array, move all the negative numbers to the beginning of the array and all non-negative numbers to the end
//Relative order of the elements does not need to be preserved
package Arrays;

public class MoveNegativesToSide {
    public static int[] moveNegative(int[] arr){
        if(arr == null || arr.length == 0) return arr;
        int left = 0;
        int right = arr.length - 1;
        while(left < right) {
            if(arr[left] < 0) left++;
            else if(arr[right] >= 0) right--;
            else {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
        return arr;
    }

    public static void main(String[] args){
        int[] arr = {1,-2,3,-4,5,-6};
        moveNegative(arr);
        for(int a : arr) System.out.print(a + " ");
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)