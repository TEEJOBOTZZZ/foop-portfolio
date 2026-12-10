import java.util.Scanner;

public class Turon{
    public static void main(String[] args){
        
        Scanner tj = new Scanner(System.in);
        final double price = 15;
        int days = tj.nextInt();
        
        int totalpiece = 0;
        int soldout = 0;
        int day = 1;
        while(day <= days) {
            int piece = tj.nextInt();
            System.out.printf("Day %d: %d pieces%n", day, piece);
            totalpiece += piece;
            day += 1;
            if (piece >= 120){
                soldout++;
            }
        }
        double totalsales = (double) totalpiece * price;
        double avg = (double) totalpiece / days;
        System.out.printf("Total Pieces: %d%n", totalpiece);
        System.out.printf("Total Sales: P%.2f%n", totalsales);
        System.out.printf("Average per Day: %.2f%n", avg);
        System.out.printf("Sold-out Days: %d%n", soldout);
    }
}