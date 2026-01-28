//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
//    An Inventory Manager for an online store.
//    Item (Laptop, Mouse, etc.)

//    (data of items) variables / attributes
//    name → String
//    quantity → int
//    price → double

//    (actions)methods
//    add stock
//    remove stock
//    calculate value
//    display details
    public static void main(String[] args){
                Item laptop = new Item("laptop",10,1000);
                Item mouse  = new Item("Mouse",50,100);

        laptop.addStock(5);
        laptop.removeStock(3);
        laptop.displayItem();


        mouse.addStock(10);
        mouse.removeStock(5);
        laptop.displayItem();
    }

}