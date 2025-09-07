// Exercise 8: Array of Strings
// Bruce often mixes primitives with objects.
// Task:
// 1.Create an array of String with 5 names.
// 2.Write a method findName(String[] arr, String name) that returns true if the name exists.
// 3.Test it with different names.


import java.util.*;

class eight{

    public static boolean findName(String[] arr, String name){
        return(Arrays.stream(arr).anyMatch(name::equals));
    }
    public static void main(String[] args) {
        String[] names = {"Amit","Aman","Arun","Anuj","Amrit"};

        System.out.println(findName(names,"Amit"));
        System.out.println(findName(names,"Anuj"));
        System.out.println(findName(names,"Sanvi"));
        System.out.println(findName(names,"Vrinda"));
        System.out.println(findName(names,"Aman"));
    }
}