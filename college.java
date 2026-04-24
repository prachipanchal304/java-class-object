//College Class 
import java.util.Scanner; 
 
class College { 
    String name, city; 
    int students; 
 
    College(String n, String c, int s) { 
        name = n; 
        city = c; 
        students = s; 
    } 
 
    void display() { 
        System.out.println("College Name: " + name); 
        System.out.println("City: " + city); 
        System.out.println("Students: " + students); 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter College Name: "); 
        String n = sc.next(); 
 
        System.out.print("Enter City: "); 
        String c = sc.next(); 
 
        System.out.print("Enter No of Students: "); 
        int s = sc.nextInt(); 
 
        College col = new College(n, c, s); 
        col.display(); 
    } 
} 
 

