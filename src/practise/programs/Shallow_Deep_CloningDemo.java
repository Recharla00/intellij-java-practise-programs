package practise.programs;


import java.util.ArrayList;
import java.util.List;

class Pizza implements Cloneable {
    String size;
    List<String> toppings;

    Pizza(String size, List<String> toppings) {
        this.size = size;
        this.toppings = toppings;
    }
    // Shallow Clone
    public Pizza shallowClone() {
        try {
            return (Pizza) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
    // Deep Clone
    public Pizza deepClone() {
        List<String> clonedToppings = new ArrayList<>(toppings); // new list
        return new Pizza(this.size, clonedToppings);
    }
    @Override
    public String toString() {
        return "Pizza [size=" + size + ", toppings=" + toppings + "]";
    }
}

public class Shallow_Deep_CloningDemo {
    public static void main(String[] args) {
        List<String> toppings = new ArrayList<>();
        toppings.add("Cheese");
        toppings.add("Olives");
        Pizza original = new Pizza("Large", toppings);
        // Shallow clone
        Pizza shallowCopy = original.shallowClone();

        // Deep clone
        Pizza deepCopy = original.deepClone();

        // Modify toppings in original
        original.toppings.add("Pepperoni");
        System.out.println("Original:     " + original);
        System.out.println("Shallow Copy: " + shallowCopy);
        System.out.println("Deep Copy:    " + deepCopy);
    }
}
