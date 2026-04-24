//Book class
import java.util.Scanner; 
class Book { 
    String title, author; 
    double price; 
 
    Book(String t, String a, double p) { 
        title = t; 
        author = a; 
        price = p; 
    } 
 
    void show() { 
        System.out.println("Title: " + title); 
        System.out.println("Author: " + author); 
        System.out.println("Price: " + price); 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter Title: "); 
        String t = sc.next(); 
 
        System.out.print("Enter Author: "); 
        String a = sc.next(); 
 
        System.out.print("Enter Price: "); 
        double p = sc.nextDouble(); 
 
        Book b = new Book(t, a, p); 
        b.show(); 
    } 
} 
