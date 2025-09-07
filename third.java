// Exercise 3: Jagged Arrays
// Bruce shows arrays of arrays where rows can have different lengths.
// Task:
// 1.Create a jagged array with 3 rows.
// Row 1 → 2 elements
// Row 2 → 4 elements
// Row 3 → 3 elements
// 2.Fill it with sequential numbers.
// 3.Print it row by row.


class third{
    public static void main(String[] args) {
        int[][] a = new int[3][];

        a[0] = new int[2];
        a[1] = new int[4];
        a[2] = new int[3];

        int count = 1;

        for (int i=0;i<a.length;i++){
            for (int j = 0; j < a[i].length; j++) {
                a[i][j] = count++;
            }
        }

        for (int i=0;i<a.length;i++){
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }

        
    }
}