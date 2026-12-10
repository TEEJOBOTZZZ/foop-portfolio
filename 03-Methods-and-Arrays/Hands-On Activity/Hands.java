import java.util.Scanner;

public class Hands{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        
        int count = 1;
        int[]  num = new int[5];
        for (int numbers = 0; numbers<5; numbers++){
            num[numbers] = input.nextInt();
        }
        
        input.nextLine();
        System.out.println("Your favorite numbers are: ");
        
        for (int numbers = 0; numbers < 5; numbers++){
            System.out.printf("Number %d: ", count);
            System.out.println(num[numbers]);
            count++;
        }
        
    }
}