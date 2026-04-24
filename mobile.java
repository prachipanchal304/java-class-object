//mobile phone class
import java.util.Scanner; 
class Mobile { 
    String brand; 
    int ram; 
    double price; 
 
    Mobile(String b, int r, double p) { 
        brand = b; 
        ram = r; 
        price = p; 
    } 
 
    void show() { 
        System.out.println("Brand: " + brand); 
        System.out.println("RAM: " + ram + "GB"); 
        System.out.println("Price: " + price); 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter Brand: "); 
        String b = sc.next(); 
 
        System.out.print("Enter RAM: "); 
        int r = sc.nextInt(); 
 
        System.out.print("Enter Price: "); 
        double p = sc.nextDouble(); 
 
        Mobile m = new Mobile(b, r, p); 
        m.show(); 
    } 
}