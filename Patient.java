//Hospital Patient Class 
import java.util.Scanner; 
 
class Patient { 
    int id; 
    String name, disease; 
 
    Patient(int i, String n, String d) { 
        id = i; 
        name = n; 
        disease = d; 
    } 
 
    void show() {
    	 System.out.println("Patient ID: " + id); 
        System.out.println("Name: " + name); 
        System.out.println("Disease: " + disease); 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter ID: "); 
        int i = sc.nextInt(); 
 
        System.out.print("Enter Name: "); 
        String n = sc.next(); 
 
        System.out.print("Enter Disease: "); 
        String d = sc.next(); 
 
        Patient p = new Patient(i, n, d); 
        p.show(); 
    } 
}