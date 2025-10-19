package designpatterns.programs;

public class ProxyDP_Client {
    public static void main(String[] args) {
        PizzaProxy pizza1 = new PizzaProxyClass("Margherita", true);
        pizza1.makePizza();  // Chef available → Makes pizza

        PizzaProxy pizza2 = new PizzaProxyClass("Pepperoni", false);
        pizza2.makePizza();  // Chef not available → Blocked
    }
}
//Step 1: Common Interface
interface PizzaProxy {
    void makePizza();
}
//Step 2: Real Object (Actual Service)
class RealPizza implements PizzaProxy {
    private String type;

    public RealPizza(String type) {
        this.type = type;
    }

    @Override
    public void makePizza() {
        System.out.println("Making a real " + type + " pizza...");
    }
}
//Step 3: Proxy Class
class PizzaProxyClass implements PizzaProxy {
    private RealPizza realPizza;
    private String type;
    private boolean isChefAvailable;

    public PizzaProxyClass(String type, boolean isChefAvailable) {
        this.type = type;
        this.isChefAvailable = isChefAvailable;
    }

    @Override
    public void makePizza() {
        if (isChefAvailable) {
            if (realPizza == null) {
                realPizza = new RealPizza(type); // Lazy loading
            }
            realPizza.makePizza();
        } else {
            System.out.println("Chef is not available! Cannot make " + type + " pizza now.");
        }
    }
}