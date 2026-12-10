import java.util.Scanner;

public class CondoUnit{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
            
            int firstfloor = sc.nextInt();
            int finalfloor = sc.nextInt();
            int units = sc.nextInt();
            int totalunits = 0;
            
            for(int floor = firstfloor; floor <= finalfloor; floor++){
                if (floor == 13){
                    continue; 
                }
                System.out.printf("Floor %d:", floor);
                for(int unit = 1; unit <= units; unit++){
                    System.out.print(" " + (floor * 100 + unit));
                    totalunits++;
                }
                System.out.printf("%n");
            }
            System.out.printf("Total Units: %d", totalunits);
            
        
    }
}