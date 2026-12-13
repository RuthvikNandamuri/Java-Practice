class Wallet {
    //UserName 
    String ownerName;
    //accountBalance
    double balance;

    //method for update money
    void toUp(double amount) {
        balance += amount;
        System.out.println(ownerName+" wallet topped up by "+amount+". New balance: "+balance);
    }
    //method for deducts money
    void pay(double amount) {
      
        //Condition for checking sufficient balance
        if(balance >= amount) {
            balance -= amount;
            System.out.println(ownerName + " paid " + amount + ". New balance: " + balance);
        }
        else {
            System.out.println("Insufficient funds");
        }

    }
}
public class Task1 {
    public static void main(String[] args) {

        //Creating object for userA
        Wallet userA = new Wallet();

        //Assiging UserName
        userA.ownerName = "Alice";
        //Assiging balance
        userA.balance = 500.0;
        //Calling toUpMethod
        userA.toUp(1000.0);
        //Calling payMethod
        userA.pay(200.0);
        

        //Creating object for userB
        Wallet userB = new Wallet();

        //Assigning UserName 
        userB.ownerName = "Bob";
        //Assigning balance
        userB.balance = 1000.0;
        //Calling toUpMethod
        userB.toUp(2000.0);
        //Calling payMethod
        userB.pay(3500.0);


    }
}