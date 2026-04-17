import java.util.Scanner;
class FoodItem {
    protected String itemName;
    protected double price;
    protected int quantity;

    public FoodItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public void calculateBill() {
        double total = price * quantity;
        System.out.println("Item Name: " + itemName);
        System.out.println("Price: Rs." + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: Rs." + total);
    }
}

class VegFood extends FoodItem {

    public VegFood(String itemName, double price, int quantity) {
        super(itemName, price, quantity);
    }

    @Override
    public void calculateBill() {
    double total = price * quantity;
    System.out.println("Food Type: Veg");
    System.out.println("Total Bill: " + total);
    }
}

class NonVegFood extends FoodItem {

    public NonVegFood(String itemName, double price, int quantity) {
        super(itemName, price, quantity);
    }

    @Override
    public void calculateBill() {
    double total = price * quantity;
    System.out.println("Food Type: Non-Veg");
    System.out.println("Total Bill: " + total);
    }
}

public class OnlineFoodOrderingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FoodItem food = null;

        System.out.println("Online Food Ordering App");
        System.out.println("1. Veg Food");
        System.out.println("2. Non-Veg Food");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        if (choice == 1) {
            food = new VegFood(name, price, quantity);
        } 
        else if (choice == 2) {
            food = new NonVegFood(name, price, quantity);
        } 
        else {
            System.out.println("Invalid Choice!");
            System.exit(0);
        }
        System.out.println("--- Bill Details ---");
        food.calculateBill();   

        sc.close();
    }
}

