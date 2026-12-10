import java.util.Scanner;

public class PEworkout{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        
        String exercise = sc.nextLine();
        int sets = sc.nextInt();
        int reps = sc.nextInt();
        int totalrep = 0;
        
        System.out.printf("Exercise: %s%n", exercise);
        for(int set = 1; set <= sets; set++){
            System.out.printf("Set %d:", set);
            for(int rep = 1; rep <= reps; rep++){
                System.out.print(" " + rep);
                totalrep++;
            }
            System.out.printf("%n");
        }
        System.out.printf("Total Reps: %d", totalrep);
        
    }
}