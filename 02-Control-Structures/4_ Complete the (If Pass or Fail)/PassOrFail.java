import java.util.Scanner;

public class PassOrFail{
    public static void main(String[] args){
    
    Scanner tj = new Scanner(System.in);
    System.out.print("Name: ");
    String name = tj.nextLine();
    System.out.print("Grade: ");
    int grade = tj.nextInt();
    
    System.out.printf("Name: %s%n", name);
    System.out.printf("Grade: %d%n", grade);
    if (grade >= 75) {
System.out.println("Remarks: Passed");
}
else {
 System.out.println("Remarks: Failed");
}
    
    }
}