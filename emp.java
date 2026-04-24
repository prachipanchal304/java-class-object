import java.util.Scanner; 
 
class Employee { 
    int id; 
    String name; 
    double salary; 
 
    Employee(int i, String n, double s) { 
        id = i; 
        name = n; 
        salary = s; 
    } 
 
    void display() { 
        System.out.println("ID: " + id); 
        System.out.println("Name: " + name); 
        System.out.println("Salary: " + salary);
    }
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter Employee ID: "); 
        int i = sc.nextInt(); 
 
        System.out.print("Enter Name: "); 
        String n = sc.next(); 
 
        System.out.print("Enter Salary: "); 
        double s = sc.nextDouble(); 
 
        Employee e = new Employee(i, n, s); 
        e.display(); 
    } 
}