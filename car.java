//car class
import java.util.Scanner; 
 
class Car { 
    String brand, model; 
    double price; 
 
    Car(String b, String m, double p) { 
        brand = b; 
        model = m; 
        price = p; 
    } 
 
    void display() { 
        System.out.println("Brand: " + brand); 
        System.out.println("Model: " + model); 
        System.out.println("Price: " + price); 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter Brand: "); 
        String b = sc.next(); 
 
        System.out.print("Enter Model: "); 
        String m = sc.next(); 
 
        System.out.print("Enter Price: "); 
        double p = sc.nextDouble(); 
 
        Car c = new Car(b, m, p); 
        c.display(); 
    } 
}