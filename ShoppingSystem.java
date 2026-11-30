
interface Payment {

    void pay(double amount);

    // Default method
    default void status() {
        System.out.println("Payment status");
    }

    // Static interface method
    static boolean isValid(double amount) {
        return amount > 0;
    }
}

interface Refund {

    void refund(double amount);

    default void status() {
        System.out.println("Refund status");
    }
}

// Multiple interfaces
class UPIPayment implements Payment, Refund {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("UPI refund: " + amount);
    }

    // Resolving diamond problem
    @Override
    public void status() {
        Payment.super.status();
        Refund.super.status();
    }

    void verifyUPI() {
        System.out.println("UPI verified");
    }
}

class CardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using Card: " + amount);
    }
}

abstract class Product {

    private String name;
    private double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    abstract double calculateDiscount();
}

class Electronics extends Product {

    Electronics(String name, double price) {
        super(name, price);
    }

    @Override
    double calculateDiscount() {
        return getPrice() * 0.10;
    }
}

class Clothing extends Product {

    Clothing(String name, double price) {
        super(name, price);
    }

    @Override
    double calculateDiscount() {
        return getPrice() * 0.20;
    }
}

class Customer {

    private String name;

    Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Aggregation
class Cart {

    private Product[] products;

    Cart(Product[] products) {
        this.products = products;
    }

    double calculateTotal() {
        double total = 0;

        for (Product p : products) {
            double discount = p.calculateDiscount();
            double finalPrice = p.getPrice() - discount;

            System.out.println(p.getName()
                    + ": " + finalPrice);

            total += finalPrice;
        }

        return total;
    }
}

class Invoice {

    void generate(double amount) {
        System.out.println("Invoice generated: " + amount);
    }
}

class Order {

    // Association
    private Customer customer;

    // Composition
    private final Invoice invoice = new Invoice();

    Order(Customer customer) {
        this.customer = customer;
    }

    // Loose coupling through interface
    void placeOrder(Cart cart, Payment payment) {

        System.out.println("Customer: " + customer.getName());

        double total = cart.calculateTotal();

        if (Payment.isValid(total)) {
            payment.pay(total);
            invoice.generate(total);
        } else {
            System.out.println("Invalid order amount");
        }
    }
}

public class ShoppingSystem {

    public static void main(String[] args) {

        Customer customer = new Customer("Ravi");

        // Upcasting
        Product p1 = new Electronics("Laptop", 50000);
        Product p2 = new Clothing("Shirt", 2000);

        Product[] products = {p1, p2};

        Cart cart = new Cart(products);

        Payment payment = new UPIPayment();

        // Safe downcasting
        if (payment instanceof UPIPayment) {

            UPIPayment upi = (UPIPayment) payment;
            upi.verifyUPI();
        }

        Order order = new Order(customer);
        order.placeOrder(cart, payment);

        payment.status();

        // Runtime polymorphism
        payment = new CardPayment();
        order.placeOrder(cart, payment);
    }
}
