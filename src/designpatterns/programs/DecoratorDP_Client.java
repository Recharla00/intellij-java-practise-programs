package designpatterns.programs;
//Client Code
public class DecoratorDP_Client{
    public static void main(String[] args) {
        PizzaDecorator pizza = new BasicPizza();
        System.out.println(pizza.getDescription() + " => $" + pizza.getCost());

        // Add cheese topping
        pizza = new CheeseDecorator(pizza);
        System.out.println(pizza.getDescription() + " => $" + pizza.getCost());

        // Add mushrooms on top
        pizza = new MushroomDecorator(pizza);
        System.out.println(pizza.getDescription() + " => $" + pizza.getCost());
    }
}
// Component Interface
interface PizzaDecorator {
    String getDescription();
    double getCost();
}
//Step 2: Concrete Component
class BasicPizza implements PizzaDecorator {
    @Override
    public String getDescription() {
        return "Basic Pizza";
    }

    @Override
    public double getCost() {
        return 5.0; // base cost
    }
}
//Step 3: Abstract Decorator
abstract class PizzaDecoratorClass implements PizzaDecorator {
    protected PizzaDecorator pizza;  // wrapped object

    public PizzaDecoratorClass(PizzaDecorator pizza) {
        this.pizza = pizza;
    }

    public String getDescription() {
        return pizza.getDescription();
    }

    public double getCost() {
        return pizza.getCost();
    }
}
//Step 4: Concrete Decorators (Toppings)
class CheeseDecorator extends PizzaDecoratorClass {
    public CheeseDecorator(PizzaDecorator pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Cheese";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 2.0;
    }
}

class MushroomDecorator extends PizzaDecoratorClass {
    public MushroomDecorator(PizzaDecorator pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Mushrooms";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 1.5;
    }
}