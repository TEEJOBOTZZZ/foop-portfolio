public class Format{
    public static void main(String[] args){
        
        String mountain = "Mount Apo";
        int height = 2954;
        float formula = 3.28084f;
        double feet = height * formula;
        
        System.out.printf("Mountain: %s%n", mountain);
        System.out.printf("Height: %d meters %n", height);
        System.out.printf("Height in feet: %.2f%n", feet);
        
    }
}