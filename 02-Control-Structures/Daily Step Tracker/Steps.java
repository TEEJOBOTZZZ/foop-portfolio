import java.util.Scanner;

public class Steps{
    public static void main(String[] args){
        
        Scanner tj = new Scanner(System.in);
        final int goal = 10000;
        int days = tj.nextInt();
        
        int total = 0;
        int goalday = 0;
        int day = 1;
        while(day <= days) {
            int steps = tj.nextInt();
            System.out.printf("Day %d: %d steps%n", day, steps);
            total += steps;
            if (steps >= goal) {
                goalday++;
                
            }
            day++;
        }
        
        double avg = (double) total / days;
        System.out.printf("Total Steps: %d%n", total);
        System.out.printf("Average Steps: %.2f%n", avg);
        System.out.printf("Days Goal Reached: %d%n", goalday);
    
    }
}