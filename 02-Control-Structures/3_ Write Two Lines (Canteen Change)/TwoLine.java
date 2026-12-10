import java.util.Scanner;

public class TwoLine{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Price: ");
        double price = sc.nextDouble();
        System.out.print("Quantity: ");
        double quantity = sc.nextDouble();
        System.out.print("Cash: ");
        double cash = sc.nextDouble();
        double total = price * quantity;
        double change = cash - total;
        
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
    }
}