import java.util.Scanner;

public class Allowance{
    public static void main(String[] args){
        
        Scanner dre = new Scanner(System.in);
        // System.out.print("Name: ");
        String name = dre.nextLine();
        // System.out.print("Weekly Allowance: ");
        double weekly = dre.nextDouble();
        double daily = weekly / 5;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weekly Allowance: P%.2f%n", weekly);
        System.out.printf("Daily Allowance: P%.2f%n", daily);
    }
}