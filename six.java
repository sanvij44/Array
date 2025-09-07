// Exercise 6: Sorting & Searching
// Using java.util.Arrays.
// Task:
// 1.Create an array {7, 2, 9, 4, 1}.
// 2.Sort it using Arrays.sort().
// 3.Search for 4 using Arrays.binarySearch().
// 4.Print the sorted array and index of 4.




import java.util.Arrays;

class six{
    public static void main(String[] args) {
        int[] arr = {7,2,9,4,1};
        Arrays.sort(arr);
        System.out.print(Arrays.toString(arr));
        System.out.println();
        int index = Arrays.binarySearch(arr,4);
        System.out.print(index);
        
    }
}