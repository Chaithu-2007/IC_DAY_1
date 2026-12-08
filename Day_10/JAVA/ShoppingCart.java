package JAVA;
import java.util.*;

class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return name + " Price: " + price + " Quantity: " + quantity;
    }
}

public class ShoppingCart {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();

        while (true) {

            System.out.println("\n1.Add Product");
            System.out.println("2.Display Cart");
            System.out.println("3.Remove Product");
            System.out.println("4.Update Quantity");
            System.out.println("5.Total Amount");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Product Name: ");
                    String name = sc.next();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    cart.add(new Product(name, price, quantity));
                    System.out.println("Product Added");
                    break;

                case 2:
                    for (Product p : cart) {
                        System.out.println(p);
                    }
                    break;

                case 3:
                    System.out.print("Enter Product Name: ");
                    String removeName = sc.next();

                    boolean removed = false;

                    Iterator<Product> it = cart.iterator();

                    while (it.hasNext()) {
                        Product p = it.next();

                        if (p.name.equalsIgnoreCase(removeName)) {
                            it.remove();
                            removed = true;
                            System.out.println("Product Removed");
                            break;
                        }
                    }

                    if (!removed) {
                        System.out.println("Product Not Found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product Name: ");
                    String updateName = sc.next();

                    boolean updated = false;

                    for (Product p : cart) {
                        if (p.name.equalsIgnoreCase(updateName)) {
                            System.out.print("Enter New Quantity: ");
                            p.quantity = sc.nextInt();
                            System.out.println("Quantity Updated");
                            updated = true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Product Not Found");
                    }
                    break;

                case 5:
                    double total = 0;

                    for (Product p : cart) {
                        total += p.price * p.quantity;
                    }

                    System.out.println("Total Amount: " + total);
                    break;

                case 6:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
