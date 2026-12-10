import java.util.Scanner;

public class Shirt{
    public static void main(String[] args){
        
        Scanner tj = new Scanner(System.in);
        //System.out.print("Shirts: ");
        int shirts = tj.nextInt();
        tj.nextLine();
        //System.out.print("Buyer: ");
        String buyer = tj.nextLine();
        //System.out.print("Size: ");
        String size = tj.nextLine();
        //System.out.print("Pay Amount: ");
        double pay = tj.nextDouble();
        int pack = (shirts/5);
        int loose = (shirts%5);
        double total = (shirts * 285.00);
        int percent =(int) ((pay/total) * 100);
        double bal = (total - pay);
        boolean fullypaid = pay >= total;
        
        System.out.printf("Buyer: %s%n", buyer);
        System.out.println("Size: "+ size.charAt(0));
        System.out.printf("Shirts: %d%n", shirts);
        System.out.printf("Packs of 5: %d%n", pack);
        System.out.printf("Loose Shirts: %d%n", loose);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Amount Paid: P%.2f%n", pay);
        System.out.printf("Balance: P%.2f%n", bal);
        System.out.printf("Percent Paid: %d%%%n", percent);
        System.out.println("Fully Paid: "+ fullypaid);
    }
}
