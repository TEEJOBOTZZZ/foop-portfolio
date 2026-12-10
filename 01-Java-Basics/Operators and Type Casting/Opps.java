public class Opps{
    public static void main(String[] args){
        int seconds = 4000;
        int hours = seconds / 3600;
        int minutes = seconds % 3600 / 60;
        int sec = seconds % 3600 % 60;
        System.out.println(seconds + " seconds = " + hours + " hr " + minutes + " min " + sec + " sec " );
        
        int average = 85+90+78;
        double avg = (double) average/3;
        boolean IsEven = (seconds % 2 == 0);
        System.out.println("Average of 85, 90, 78 = " + avg);
        System.out.println("Is " + seconds + " even? " + IsEven);
        
    }
}