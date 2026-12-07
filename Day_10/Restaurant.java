
import java.util.ArrayList;

class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Customer {
    String name;

    Customer(String name) {
        this.name = name;
    }
}

class Order {
    ArrayList<MenuItem> items = new ArrayList<>();

    void addItem(MenuItem item) {
        items.add(item);
    }

    double totalBill() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.price;
        }
        if (total >= 1000) {
            total = total - total * 0.10;
        }
        return total;
    }
}

class Restaurant {
    ArrayList<MenuItem> menu = new ArrayList<>();

    void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    public static void main(String[] args) {
        Restaurant r = new Restaurant();
        Customer c = new Customer("Anil");
        Order o = new Order();

        MenuItem m1 = new MenuItem("Pizza", 500);
        MenuItem m2 = new MenuItem("Burger", 300);
        MenuItem m3 = new MenuItem("Pasta", 400);

        r.addMenuItem(m1);
        r.addMenuItem(m2);
        r.addMenuItem(m3);

        o.addItem(m1);
        o.addItem(m2);
        o.addItem(m3);

        System.out.println("Customer: " + c.name);
        System.out.println("Total Bill: " + o.totalBill());
    }
}
