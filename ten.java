// Exercise 10: Matrix Diagonal Sum
// A slightly advanced exercise.
// Task:
// 1.Create a 3x3 matrix.
// 2.Fill it with numbers 1–9.
// 3.Find the sum of the primary diagonal.
// 4.Find the sum of the secondary diagonal.


class ten{
    public static void main(String[] args) {
        int[][] arr = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        int primarySum = 0;
        int secondarySum = 0;

        for(int i = 0;i<arr.length;i++){
            primarySum += arr[i][i];
            secondarySum += arr[i][arr.length-i-1];
        }

        for(int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j] + "  ");
            }
            System.out.println(); 
        }

        System.out.println(primarySum);
        System.out.println(secondarySum);
    }
}