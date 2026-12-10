import java.util.Scanner;

public class BMI{
    public static void main(String[] args){
        
        Scanner tj = new Scanner(System.in);
        //System.out.print("Name: ");
        String name = tj.nextLine();
        //System.out.print("Weight: ");
        Double kg = tj.nextDouble();
        //System.out.print("Height: ");
        double cm = tj.nextDouble();
        double m = (cm/100);
        double bmi = (kg)/(m*m);
        boolean normal = bmi >= 18.5 && bmi <= 24.9;
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", kg);
        System.out.printf("Height: %.2f m%n", m);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.println("Normal BMI: " + normal);
    }
}