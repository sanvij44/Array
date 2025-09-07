// Exercise 9: Reverse an Array
// A classic array manipulation task.
// Task:
//1.Create an array {1, 2, 3, 4, 5}.
//2.Write a method to reverse it in-place.
//3.Print original and reversed arrays.

import java.util.*;

class nine{

    public static void reverseArray(int[] arr){
        int left = 0;
        int right = arr.length-1;

        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        

        int[] number={1,2,3,4,5};

        System.out.println(Arrays.toString(number));

        reverseArray(number);

        System.out.println(Arrays.toString(number));
    }
}