package designpatterns.programs;

class PizzaCustomized {
    // Required fields
    private String size;
    // Optional fields
    private boolean cheese;
    private boolean pepperoni;
    private boolean olives;
    private boolean mushrooms;

    // Private constructor (only Builder can create Customized Pizza)
    public  PizzaCustomized(PizzaBuilder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.olives = builder.olives;
        this.mushrooms = builder.mushrooms;
    }
    @Override
    public String toString() {
        return "Pizza [size=" + size + ", cheese=" + cheese +", pepperoni=" + pepperoni +", olives=" + olives +", mushrooms=" + mushrooms + "]";
    }
    // Static nested Builder class
    static class PizzaBuilder {
        private String size;
        private boolean cheese;
        private boolean pepperoni;
        private boolean olives;
        private boolean mushrooms;
        // Constructor with required parameter
        public PizzaBuilder(String size) {
            this.size = size;
        }
        // Setter-like methods (return builder for chaining)
        public PizzaBuilder cheese(boolean value) {
            this.cheese = value;
            return this;
        }
        public PizzaBuilder pepperoni(boolean value) {
            this.pepperoni = value;
            return this;
        }
        public PizzaBuilder olives(boolean value) {
            this.olives = value;
            return this;
        }
        public PizzaBuilder mushrooms(boolean value) {
            this.mushrooms = value;
            return this;
        }
        // Final build method
        public PizzaCustomized build() {
            return new PizzaCustomized(this);
        }
    }
}
public class BuilderDP_Client {
    public static void main(String[] args) {
        //PizzaCustomized pc=new PizzaCustomized();
        StringBuilder sb =new StringBuilder().append(10).append("PrasaD").append(40);
        System.out.println("sb:"+sb.toString());
        // Build a large pizza with cheese and pepperoni
        PizzaCustomized pizza1 = new PizzaCustomized.PizzaBuilder("Large")
                            .cheese(true)
                            .pepperoni(true)
                            .build();
        System.out.println(pizza1);
        // Build a medium veggie pizza with cheese, olives, mushrooms
        PizzaCustomized pizza2 = new PizzaCustomized.PizzaBuilder("Medium")
                            .cheese(true)
                            .olives(true)
                            .mushrooms(true)
                            .build();
        System.out.println(pizza2);
        // Build a small plain pizza
        PizzaCustomized pizza3 = new PizzaCustomized.PizzaBuilder("Small")
                                .cheese(false)
                                .mushrooms(true)
                                .build();
        System.out.println(pizza3);
    }
}