//Given an integer array, determine whether it is sorted in ascending order
//If sorted, return true. Otherwise, return false
package Arrays;

public class CheckIfSorted {
    public static boolean isSorted(int[] arr){
        if (arr == null || arr.length < 2) {
            return true; // An empty array or single element array is considered sorted
        }
        for(int i = 0; i < arr.length - 1; i++){
            if(arr[i] > arr[i + 1]){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr = {10, 25, 7, 40, 15};
        boolean sorted = isSorted(arr);
        System.out.println("Sorted : " + sorted);
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)