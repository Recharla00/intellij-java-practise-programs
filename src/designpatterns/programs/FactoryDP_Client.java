package designpatterns.programs;

interface Pizza{
    void prepare();
}

class PaneerPizza implements Pizza{
    public void prepare() {
        System.out.println("Paneer Pizza is prepared");
    }
    public void eat() {
        System.out.println("Paneer Pizza is eaten by customer");
    }
}
class ChickenPizza implements Pizza{
    public void prepare() {
        System.out.println("Chicken Pizza is prepared");
    }
    public void eat() {
        System.out.println("Chicken Pizza is eaten by customer");
    }
}
class FactoryDP {
    public static Pizza createPizza(String pizzaType){
        if(pizzaType.equalsIgnoreCase("Paneer")){
            return new PaneerPizza();
        }
        if(pizzaType.equalsIgnoreCase("Chicken")){
            return new ChickenPizza();
        }
        throw new IllegalArgumentException("Unknown pizza type: " + pizzaType);
    }
}
public class FactoryDP_Client {
    public static void main(String[] args) {
        Pizza pizza = FactoryDP.createPizza("Chicken");
        pizza.prepare();
        Pizza paneerPizza = FactoryDP.createPizza("Paneer");
        paneerPizza.prepare();
        //Pizza vegPizza = FactoryDP.createPizza("Veg");
        //vegPizza.prepare();  // Gets NullPointerExpetion as the veg pizza implementation is not available.
    }
}

