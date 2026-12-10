import java.util.Scanner;

public class SeatPlan{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        
        int rows = sc.nextInt();
        int columns = sc.nextInt();
        int seat = 1;
        
        for(int row = 1; row <= rows; row++) {
            System.out.printf("Row %d:", row);
            for (int column = 1; column <= columns; column++) {
                System.out.printf("%4d%n", seat);
                seat++;
            }
        }
        int total = seat - 1;
        System.out.printf("Total Seats: %s", total);
    }
}