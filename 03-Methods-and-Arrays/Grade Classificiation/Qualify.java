import java.util.Scanner;

public class Qualify{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
        
        int pass = 0;
        int fail = 0;
        int times = input.nextInt();
        int[] grade = new int[times];
        
        for(int grades = 0; grades < times; grades++){
            grade[grades] = input.nextInt();
        }
        
        System.out.println("Results:");
        
        for(int grades = 0; grades < times; grades++){
            if(grade[grades] >= 75){
                pass++;
            }else{
                fail++;
            }
        }
        System.out.println("Pass: " + pass);
        System.out.println("Fail: " + fail);
        
       
        
        
        
        
        
    }
}