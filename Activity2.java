import java.util.Scanner;
import java.util.ArrayList;
class ItemList {
    protected String itemName;
    protected double price;
    protected int sold;
    protected int stock;

    // System Constructor
    public ItemList(String itemName, double price, int stock) {
        this.itemName = itemName;
        this.price = price;
        this.stock = stock;
        this.sold = 0;
    }

    // System Getters
    public String Item() {
        return itemName;
    }

    public double Price() {
        return price;
    }

    public int Sold() {
        return sold;
    }

    public int Stocks() {
        return stock;
    }
    
    public void logDetails() {
        System.out.println("Item: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Stock Available: " + stock);
        System.out.println("Sold: " + sold);
        System.out.println("--------------------------");
    }

    public void buy() {
        if (stock > 0) {
            stock--;
            sold++;
            System.out.println("You bought 1 " + itemName);
        } else {
            System.out.println("No stock available for " + itemName);
        }
    }

    public void returnItem() {
        if (sold > 0) {
            stock++;
            sold--;
            System.out.println("You returned 1 " + itemName);
        } else {
            System.out.println("No items sold to return for " + itemName);
        }
    }
}
public class Activity2{
    public static void main(String[] args) {
        Scanner mysc = new Scanner(System.in);
        ArrayList<Item> items = new ArrayList<>();

        //ITEM LISTS
        items.add(new Item("Notebook", 50, 10));
        items.add(new Item("Ballpen", 10, 5));
        items.add(new Item("Eraser", 5, 1));
        //MENU
        int menu;
        do {
            System.out.println("\n==== J-Z SCHOOL SUPPLIES ====");
            System.out.println("1. Buy Item");
            System.out.println("2. Return Item");
            System.out.println("3. Add New Stocks & Item");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            menu = mysc.nextInt();

            switch (menu) {
                case 1: 
                 
                       for (int i = 0; i < items.size(); i++) {
                        System.out.println((i + 1) + ". ");
                        items.get(i).logDetails();
                    }
                    System.out.print("Enter item number to buy: ");
                    int buyIndex = mysc.nextInt() - 1;
                    if (buyIndex >= 0 && buyIndex < items.size()) {
                        items.get(buyIndex).buy();
                    } else {
                        System.out.println("Invalid item number!");
                    }
                    break;

                case 2: 
                    System.out.print("Enter item number to return: ");
                    int returnIndex = mysc.nextInt() - 1;
                    if (returnIndex >= 0 && returnIndex < items.size()) {
                        items.get(returnIndex).returnItem();
                    } else {
                        System.out.println("Invalid item number!");
                    }
                    break;
                case 3: 
                    mysc.nextLine(); 
                    System.out.print("Enter item name: ");
                    String name = mysc.nextLine();
                    System.out.print("Enter item price: ");
                    double price = mysc.nextDouble();
                    System.out.print("Enter stock quantity: ");
                    int stock = mysc.nextInt();

                    items.add(new Item(name, price, stock));
                    System.out.println("Item added successfully!");
                    break;

                case 4:
                        System.out.println("Thank you for buying!");
                    break;
                    
                default:
                    System.out.println("Invalid choice! Try Again");
            }
        } while (menu != 4);

        mysc.close();
    }
}