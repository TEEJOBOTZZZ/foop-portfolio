import java.util.Scanner;

public class Main{
    
    public static void main(String[] args){
        
    Scanner sc = new Scanner(System.in);
    
    String name = sc.nextLine();
    Double price = sc.nextDouble();
    int stock = sc.nextInt();
    Double newprice = sc.nextDouble();
    
    CoopItem item = new CoopItem(name, price, stock);
    item.showInfo();
    
   
    item.setPrice(newprice);
    System.out.println("After price update:");
    item.showInfo();
    
    
    }
}