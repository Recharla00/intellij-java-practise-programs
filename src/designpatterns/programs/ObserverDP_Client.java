package designpatterns.programs;

import java.util.ArrayList;
import java.util.List;

public class ObserverDP_Client {
    public static void main(String[] args) {
        PizzaShop shop = new PizzaShop();

        Customer alice = new RegularCustomer("Alice");
        Customer bob = new RegularCustomer("Bob");

        shop.subscribe(alice);
        shop.subscribe(bob);

        shop.launchNewPizza("Cheese with paneer Burst");
        System.out.println("--------------------------------------");

        shop.unsubscribe(alice);
        shop.launchNewPizza("Pepperoni with chicken Special");
    }
}
//Step 1: Observer Interface
interface Customer {
    void notify(String pizzaName);
}
//Step 2: Concrete Observers
class RegularCustomer implements Customer {
    private String name;

    public RegularCustomer(String name) {
        this.name = name;
    }
    public void notify(String pizzaName) {
        System.out.println(name + " received notification: New Pizza Available - " + pizzaName);
    }
}
//Step 3: Event/Subject (Publisher)
class PizzaShop {
    private List<Customer> customers = new ArrayList<>();

    public void subscribe(Customer customer) {
        customers.add(customer);
    }

    public void unsubscribe(Customer customer) {
        customers.remove(customer);
    }

    public void launchNewPizza(String pizzaName) {
        System.out.println("PizzaShop: Launching new pizza - " + pizzaName);
        notifyCustomers(pizzaName);
    }

    private void notifyCustomers(String pizzaName) {
        for (Customer customer : customers) {
            customer.notify(pizzaName);
        }
    }
}