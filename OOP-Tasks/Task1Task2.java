//==========================================================
        /*The Task: "E-Commerce Product Inventory"*/
//==========================================================
class Product {
    //Creating productName variable
    String productName;
    //Creating price variable
    double price;
    //Creating stockQuantity variable
    int stockQuantity;

    //Creating constructor and assigning values
    Product(String productName, double price, int stockQuantity) {
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    //Method checks the quantity is enough or not
    void purchase(int quantity) {
        //Checking condition
        if(stockQuantity >= quantity)  {
            stockQuantity -= quantity;
            System.out.println("Purchased "+stockQuantity+" units of "+productName+". Total Cost : "+price*quantity);
        }
        else {
            System.out.println("Insufficient stock for "+productName+"! Available: "+stockQuantity);
        }
    }

    //Method shows the available product name, current price, and remaining stock.
    void checkInventory() {
        System.out.println("Product: "+productName+" | Price: "+price+" | Stock Left: "+stockQuantity);
    }
}
public class Task1Task2 {
    public static void main(String[] args) {
        //Creating object1
        Product object1 = new Product("laptop", 60000.0, 3);
        //Calling quantity checking method
        object1.purchase(5);
        //Available products
        object1.checkInventory();

        //============================================
        System.out.println();
        //============================================


        //Creating object2
        Product object2 = new Product("HeadPhones", 2500.0, 10);
        //Calling quantity checking method
        object2.purchase(5);
        //Available products
        object2.checkInventory();


    }
}