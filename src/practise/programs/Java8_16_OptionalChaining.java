package practise.programs;

import java.util.Optional;

public class Java8_16_OptionalChaining {
    static void main(String[] args) {
        // Traditional way
        String toppingName = null;
        PizzaJava8 pizza = new PizzaJava8();
        if (pizza != null) {
            Topping topping = pizza.getTopping();
            if (topping != null) {
                toppingName = topping.getName();
            }
        }
        System.out.println("Traditional Way:"+toppingName);

        //Using Java8
        String pizzaTopping = Optional.ofNullable(pizza)
                .map(PizzaJava8::getTopping)
                .map(Topping::getName)
                .orElse("Basic Pizza").toUpperCase();
        System.out.println("Using java 8 pizzaTopping:"+pizzaTopping);
    }
}
class PizzaJava8 {
    private Topping topping;
    public Topping getTopping() { return topping; }
}
class Topping {
    private String name;
    public String getName() { return name; }
}

