//Given a sorted integer array, remove the duplicates in place, keeping only one occurence of each element
//The original array should be modified and return number of unique elements (k)
package Arrays;

public class RemoveDuplicates {
    public static int removeDuplicates(int[] arr){
        if(arr.length == 0) return 0;
        int j = 0;
        for(int i = 1; i < arr.length; i++){
            if(arr[i] != arr[j]){
                j++;
                arr[j] = arr[i];
            }
        }
        return j + 1;
    }

    public static void main(String[] args){
        int[] arr = {10, 10, 25, 25, 7, 40, 15, 15};
        int k = removeDuplicates(arr);
        for(int i = 0; i < k; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)