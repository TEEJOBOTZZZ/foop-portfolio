import java.util.Scanner;

public class Wallat {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        
        double balance = sc.nextDouble();
        sc.nextLine();
        int choice = 0;
        double money;
        
        while(choice != 4){

            
            choice = sc.nextInt();   
    
            switch (choice){
                case 1:
                    money = sc.nextDouble();
                    balance = money + balance;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", money, balance);
                    break;
                case 2:
                    money = sc.nextDouble();
                    if (money <= balance){
                    balance = balance - money;
                    System.out.printf("Payment: P%.2f | Balance: P%.2f%n", money, balance);
                    } else {
                    System.out.printf("Payment declined. Not enough balance%n");
                    }
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4:
                    System.out.printf("Thank you! %n Final Balance: P%.2f", balance);
                    break;
                default: 
                     System.out.printf("Invalid Choice%n");
                    
            }
                
        }
        
    
             
    }
}
