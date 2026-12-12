//Given an integer array, find the second largest distinct element
package Arrays;

public class FindSecondLargestElement {
    public static Integer findSecondLargest(int[] arr){
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Array must not be null and must contain at least two distinct elements");
        }
        int largest = arr[0];
        Integer second = null;
        for(int a : arr){
            if(a > largest){
                second = largest;
                largest = a;
            }
            else if(a != largest && (second == null || a > second)){
                second = a;
            }
        }
        return second;
    }

    public static void main(String[] args) {
        int[] arr = {10, 25, 7, 40, 15};
        Integer secondLargest = findSecondLargest(arr);
        System.out.println("Second largest element: " + secondLargest);
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)