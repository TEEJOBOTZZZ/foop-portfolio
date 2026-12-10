import java.util.Scanner;

public class Fares{
    public static void main(String[] args){
        
        Scanner tj = new Scanner(System.in);
        final double minfare = 13.00;
        final double discount = 0.20;
        char pass = tj.next().charAt(0);
        double fare;
        
         if (pass == 'S'){
            System.out.println("Passenger: Student");
           fare = minfare - (minfare * discount);
        } else if (pass == 'P'){
            System.out.println("Passenger: PWD");
            fare = minfare - (minfare * discount);
        } else if (pass == 'C'){
            System.out.println("Passenger: Senior Citizen");
            fare = minfare - (minfare * discount);
        }else{
            System.out.println("Passenger: Regular");
           fare = minfare;
        }
        System.out.printf("Fare: P%.2f%n", fare);
        tj.close();
        
        
    }
}