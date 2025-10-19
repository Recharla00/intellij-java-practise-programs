package designpatterns.programs;

public class StrategyDP_Client {
    public static void main(String[] args) {
        // Customer chooses Cash
        PizzaOrder order1 = new PizzaOrder(new CashPayment());
        order1.checkout(150.0);

        // Customer chooses Credit Card
        PizzaOrder order2 = new PizzaOrder(new CreditCardPayment("1234-5678-9876-5432"));
        order2.checkout(250.0);

        // Customer chooses UPI
        PizzaOrder order3 = new PizzaOrder(new UpiPayment("prasad.recahrla@upi"));
        order3.checkout(100.0);
    }
}
//Step 1: Strategy Interface
interface PaymentStrategy {
    void pay(double amount);
}
//Step 2: Concrete Strategies
class CashPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using Cash.");
    }
}

class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using Credit Card " + cardNumber);
    }
}

class UpiPayment implements PaymentStrategy {
    private String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using UPI ID " + upiId);
    }
}
//Step 3: Context Class (Pizza Order)
class PizzaOrder {
    private PaymentStrategy paymentStrategy;  // Strategy reference

    public PizzaOrder(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(double amount) {
        paymentStrategy.pay(amount);  // Delegate to chosen strategy
    }
}