//Given an integer array, rotate the array to the left by one position
package Arrays;

public class RotateArrayLeftBy1 {
    public static int[] rotateLeftByOne(int[] arr){
        if(arr == null || arr.length == 0) return arr;
        int temp = arr[0];
        for(int i = 0; i <arr.length - 1; i++){
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = temp;
        return arr;
    }

    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5};
        rotateLeftByOne(arr);
        for(int a : arr) System.out.print(a + " ");
    }
}

//Time Complexity: O(n)
//Space Complexity: O(1)