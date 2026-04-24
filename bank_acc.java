import java.util.Scanner; 
class BankAccount { 
int accNo;
 String name; 
    double balance; 
 
    BankAccount(int a, String n, double b) { 
        accNo = a; 
        name = n; 
        balance = b; 
    } 
 
    void show() { 
        System.out.println("Account No: " + accNo); 
        System.out.println("Name: " + name); 
        System.out.println("Balance: " + balance); 
    } 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter Account Number: "); 
        int a = sc.nextInt(); 
 
        System.out.print("Enter Name: "); 
        String n = sc.next(); 
 
        System.out.print("Enter Balance: "); 
        double b = sc.nextDouble(); 
 
        BankAccount obj = new BankAccount(a, n, b); 
        obj.show(); 
    } 
} 