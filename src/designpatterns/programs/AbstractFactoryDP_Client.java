package designpatterns.programs;

interface PizzaAF {
    void prepare();
}
// Italian Style Pizzas
class ItalianPaneerPizza implements PizzaAF {
    public void prepare() { System.out.println("Preparing Italian Veg Paneer Pizza"); }
}
class ItalianChickenPizza implements PizzaAF {
    public void prepare() { System.out.println("Preparing Italian Chicken Pizza"); }
}
// American Style Pizzas
class AmericanPaneerPizza implements PizzaAF {
    public void prepare() { System.out.println("Preparing American Paneer Veg Pizza"); }
}
class AmericanChickenPizza implements PizzaAF {
    public void prepare() { System.out.println("Preparing American Chicken Cheese Pizza"); }
}
interface PizzaFactory {
    PizzaAF createPizza(String type);
}
class ItalianPizzaFactory implements PizzaFactory {
    public PizzaAF createPizza(String type) {
        if (type.equalsIgnoreCase("paneer")) return new ItalianPaneerPizza();
        else if (type.equalsIgnoreCase("chicken")) return new ItalianChickenPizza();
        throw new IllegalArgumentException("Unknown Italian pizza: " + type);
    }
}
class AmericanPizzaFactory implements PizzaFactory {
    public PizzaAF createPizza(String type) {
        if (type.equalsIgnoreCase("paneer")) return new AmericanPaneerPizza();
        else if (type.equalsIgnoreCase("chicken")) return new AmericanChickenPizza();
        throw new IllegalArgumentException("Unknown American pizza: " + type);
    }
}
public class AbstractFactoryDP_Client {
    public static void main(String[] args) {
        PizzaFactory italianFactory = new ItalianPizzaFactory();
        PizzaAF vegItalianPizza = italianFactory.createPizza("paneer");
        vegItalianPizza.prepare();
        PizzaAF nonvegItalianPizza = italianFactory.createPizza("chicken");
        nonvegItalianPizza.prepare();

        PizzaFactory americanFactory = new AmericanPizzaFactory();
        PizzaAF vegaAmericanPizza = americanFactory.createPizza("paneer");
        vegaAmericanPizza.prepare();
        PizzaAF nonvegAmericanPizza = americanFactory.createPizza("chicken");
        nonvegAmericanPizza.prepare();
}
}
