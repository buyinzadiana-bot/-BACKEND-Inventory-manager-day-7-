public class Item {
//    ITEM CLASS

    String name;
    int quantity;
    double price;

//    CONSTRUCTORS

    Item(String name, int quantity, double price){
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
     void addStock(int stockamount){
        if (stockamount > 0){
            quantity = quantity + stockamount;
        }
     }
     void removeStock(int stockamount){
        if (stockamount > 0 && stockamount <= quantity){
    quantity = quantity - stockamount;
         }
     }
     double getValue(){
        return quantity * price;
     }
     void displayItem(){
         System.out.println(
           "Item:" + name+
           ",Quantity: " + quantity +
           ", Price: " + price+
           ",Value: " + getValue()
         );
     }
}
