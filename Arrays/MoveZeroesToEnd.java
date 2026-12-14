//Given an integer array, move all zeros to the end while maintaining the relative order of the non-zero elements
//Don't create another array
package Arrays;

public class MoveZeroesToEnd {
    public static int[] moveZeroes(int[] arr){
        int j = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != 0){
                if(i != j){
                    arr[j] = arr[i];
                    arr[i] = 0;
                    j++;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args){
        int[] arr = {0, 10, 0, 25, 7, 0, 40, 15};
        moveZeroes(arr);
        for(int a : arr){
            System.out.print(a + " ");
        }
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)