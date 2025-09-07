// Exercise 2: Static vs Dynamic Initialization
// Demonstrating array initialization styles.
// Task:
// 1.Create an integer array of size 5 using dynamic allocation and fill it with squares of indices.
// 2.Create another integer array using static initialization: {10, 20, 30, 40, 50}.
// 3.Print both arrays using Arrays.toString().

import java.util.Arrays;

class second{
    public static void main(String[] args) {
        int dynamicArr[] = new int[5];
        int staticArr[] = {10,20,30,40,50};

        for(int i = 0; i<dynamicArr.length;i++){
            dynamicArr[i] = i * i;
        }

        System.out.println(Arrays.toString(dynamicArr));
        System.out.println(Arrays.toString(staticArr));
    }
}
