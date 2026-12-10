import java.util.Scanner;

public class ReportCard{
    public static void main(String[] args){
        
        Scanner tj = new Scanner(System.in);
        String name = tj.nextLine();
        int grade1 = tj.nextInt();
        tj.nextLine();
        int grade2 = tj.nextInt();
        tj.nextLine();
        int grade3 = tj.nextInt();
        tj.nextLine();
        int grade4 = tj.nextInt();
        tj.nextLine();
        double avg = (double) (grade1 + grade2 + grade3 + grade4) / 4;
        
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%n", avg);
        
        if (avg >= 90) {
            System.out.println("Descriptor: Outstanding");
        } else if (avg >= 85) {
            System.out.println("Descriptor: Very Satisfactory");
        } else if (avg >= 80) {
            System.out.println("Descriptor: Satisfactory");
        } else if (avg >= 75) {
            System.out.println("Descriptor: Fairly Satisfactory");
        } else {
            System.out.println("Descriptor: Did Not Meet Expectations");
        }
        
        if (avg >= 75) {
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
        
        if (avg >= 98) {
            System.out.println("Honor: With Highest Honors");
        } else if (avg >= 95) {
            System.out.println("Honor: With High Honors");
        } else if (avg >= 90) {
            System.out.println("Honor: With Honors");
        } else { 
            System.out.println("Honor: None");
        }
    }   
}