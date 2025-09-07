// Exercise 1: Array of Objects
// Bruce Eckel emphasizes that arrays of objects store references, not objects themselves.
// Task:
// 1.Create a class Book with fields title and author.
// 2.Create an array of 3 Book references.
// 3.Initialize each element with a new Book object.
// 4.Print out the titles of all books.


class Book{
    String title;
    String author;
    Book(String t, String a){
        title = t;
        author = a;
    }
}
public class first{
    public static void main(String[] args){
    
    Book[] books = new Book[3];

    books[0] = new Book("4 hours work week","Tim Ferris");
    books[1] = new Book("Rich Dad Poor Dad","Robert");
    books[2] = new Book("Atomic Habbits","James ");    

    System.out.println(books[0].title);
    System.out.println(books[1].title);
    System.out.println(books[2].title);  
    }
}