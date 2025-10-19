package designpatterns.programs;

public class Prototype_Client {
    public static void main(String[] args) {
        // Create original object (prototype)
        PizzaPrototype basePizza = new PizzaPrototype("Large", "Cheese");

        // Clone it
        PizzaPrototype pizza1 = (PizzaPrototype) basePizza.clone();
        PizzaPrototype pizza2 = (PizzaPrototype) basePizza.clone();

        System.out.println("Original: " + basePizza);
        System.out.println("Clone 1:  " + pizza1);
        System.out.println("Clone 2:  " + pizza2);
        System.out.println("Compare1:"+ (basePizza == pizza2));
        System.out.println("Compare2:"+ (pizza1 == pizza2));
    }
}

interface Prototype extends Cloneable {
    Prototype clone();
}

class PizzaPrototype implements Prototype {
    private String size;
    private String toppings;

    public PizzaPrototype(String size, String toppings) {
        this.size = size;
        this.toppings = toppings;
    }

    @Override
    public Prototype clone() {
        try {
            return (Prototype) super.clone();  // shallow copy
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning not supported");
        }
    }

    @Override
    public String toString() {
        return "PizzaPrototype [size=" + size + ", toppings=" + toppings + "]";
    }
}