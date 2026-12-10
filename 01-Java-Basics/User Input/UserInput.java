import java.util.Scanner;

public class UserInput{
    public static void main(String[] args){
        
        Scanner tj = new Scanner(System.in);
        // System.out.print("Name: ");
        String name = tj.nextLine();
        //System.out.print("Written Work: ");
        double ww = tj.nextDouble();
        //System.out.print("Performance: ");
        double pt = tj.nextDouble();
        double bfexam = (ww * 0.20) + (pt * 0.50);
        double scoreneed = (75 - bfexam)/(0.30);
        double highgrade = bfexam + (100 * 0.30);
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", ww);
        System.out.printf("Performance Task: %.2f%n", pt);
        System.out.printf("Grade Before Exam: %.2f%n", bfexam);
        System.out.printf("Exam Score Needed: %.2f%n", scoreneed);
        System.out.printf("Highest Possible Grade: %.2f%n", highgrade);
    }
} 