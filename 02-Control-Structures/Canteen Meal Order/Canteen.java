import java.util.Scanner;

public class Canteen{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        sc.nextLine();
        int quantity = sc.nextInt();
        String food;
        double price;
        
        switch (choice) {
    case 1:
         food = "Chicken Adobo with Rice";
         price = 65.00;
         System.out.printf("Meal: %s%n", food);
         System.out.printf("Price: P%.2f%n", price );
         System.out.printf("Quantity: %d%n", quantity);
        break;
    case 2:
         food = "Pork Sinigang with Rice";
         price = 75.00;
         System.out.printf("Meal: %s%n", food);
         System.out.printf("Price: P%.2f%n", price );
         System.out.printf("Quantity: %d%n", quantity);
         break;
    case 3:
         food = "Pancit Canton";
         price = 45.00;
         System.out.printf("Meal: %s%n", food);
         System.out.printf("Price: P%.2f%n", price );
         System.out.printf("Quantity: %d%n", quantity);
         break;
    case 4:
         food = "Tortang Talong with Rice";
         price = 55.00;
         System.out.printf("Meal: %s%n", food);
         System.out.printf("Price: P%.2f%n", price );
         System.out.printf("Quantity: %d%n", quantity);
         break;
    default:
         price = 0;
    }
        
        double total = (double) price * quantity;
        
        if (choice < 5 && choice > 0) {
            System.out.printf("Total: P%.2f%n", total );
        } else { 
            System.out.println("Invalid meal number");
        }
        
    }
}