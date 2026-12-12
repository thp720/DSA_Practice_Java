//Given an integer array, find and return the largest element
package Arrays;

public class FindLargestElement {
    public static int findLargest(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int largest = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] arr = {10, 25, 7, 40, 15};
        int largest = findLargest(arr);
        System.out.println("Largest element: " + largest);
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)