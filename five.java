// Exercise 5: Copying Arrays
// Illustrates that = copies references, not contents.
// Task:
// 1.Create an array {1, 2, 3}.
// 2.Assign it to another variable and modify the second array.
// 3.Print both arrays.
// 4.Use Arrays.copyOf() to make a real copy and show the difference.


import java.util.Arrays;

class five{
    public static void main(String[] args) {
        int[] arr1 = new int[]{1,2,3};
        int[] arr2 = Arrays.copyOf(arr1,5);

        arr2[3] = 10;
        arr2[4] = 15;

        System.out.print(Arrays.toString(arr1));
        
        System.out.println();

        System.out.print(Arrays.toString(arr2));
    }
}