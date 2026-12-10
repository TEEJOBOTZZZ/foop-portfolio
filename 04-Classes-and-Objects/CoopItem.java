public class CoopItem{
    
    private String name;
    private double price;
    private int stock;
    
    public CoopItem(String name, double price, int stock){
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    
    public void setName(String name){
        this.name = name;
    }
    public void setPrice(double price){
       if (price > 0){
       this.price = price;
       }
    }
    public void setStock(int stock){
        this.stock = stock;
    }
    
    public void showInfo(){
        System.out.printf("Item: %s%n", name);
        System.out.printf("Price: P%.2f%n", price);
        System.out.printf("Stock: %d%n", stock);
    }
    
    public String name(){
        return name;
    }
    public double price(){
        return price;
    }
    public int stock(){
        return stock;
    }
}