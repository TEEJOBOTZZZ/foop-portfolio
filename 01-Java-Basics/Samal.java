import java.util.Scanner;

public class Samal{
    public static void main(String[] args){
        
        Scanner tj = new Scanner(System.in);
        //System.out.print("Leader: ");
        String leader = tj.nextLine();
        //System.out.print("Number of people: ");
        int group = tj.nextInt();
        //System.out.print("Travel Time: ");
        int minute = tj.nextInt();
        //System.out.print("Budget per Person: ");
        double budget = tj.nextDouble();
        double boat = (group * 30.00);
        double ride = (boat * 2);
        double entfee = (group * 150.00);
        double cottage = (1500.00);
        double total = (ride + entfee + cottage);
        double contrib = (cottage/group);
        double perpeep = (60.00 + 150.00 + contrib);
        int hour = (minute / 60);
        int minutes = (minute % 60);
        boolean money = budget >= perpeep;
        
        
        System.out.println("Day trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%n", leader);
        System.out.printf("Group Size: %d%n", group);
        System.out.printf("%-14s%12s%n", "Item", "Amount(P)");
        System.out.printf("%-14s%12.2f%n","Boat Fare ", ride);
        System.out.printf("%-14s%12.2f%n","Entrance Fee", entfee);
        System.out.printf("%-14s%12.2f%n","Cottage ", cottage);
        System.out.printf("%-14s%12.2f%n","Total ", total);
        System.out.printf("%-14s%12.2f%n","Per Person ", perpeep);
        System.out.println("Travel Time: " + hour + " hr " + minutes + " min ");
        System.out.println("Within Budget: "+ money);
        
        
        
        
        
        
        
        
        
        
    }
}