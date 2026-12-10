import java.util.Scanner;

public class Library{
    public static void main(String[] args){
    
    Scanner tj = new Scanner(System.in);
    String name = tj.nextLine();
    char type = tj.next().charAt(0);
    int days = tj.nextInt();
    double fine;
    
    System.out.println("Borrower: " + name);
    System.out.printf("Days Overdue: %d%n", days);
    if (type == 'R'){
        fine = 20.00;
    } else if (type == 'F'){
        fine = 10.00;
    } else {
        fine = 5.00;
    } 
   
    double fineday = days * fine;
    System.out.printf("Fine: P%.2f%n", fineday);
    
    if (fineday >= 100){
        System.out.println("Borrowing: Suspended");
    } else {
        System.out.println("Borrowing: Allowed");
    }
    
    }
}