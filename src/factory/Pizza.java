package factory;

import java.util.ArrayList;
//the product classes: Pizza, NYStyleCheesePizza
public abstract class Pizza {
    String name;
    String dough;
    String sauce;
    ArrayList<String> toppings = new ArrayList<>();
    void prepare() {
        IO.println("Preparing " + name);
        IO.println("Tossing dough...");
        IO.println("Adding sauce...");
        IO.println("Adding toppings: ");
        for (String topping : toppings) {
            IO.println(" " + topping);
        }
    }
    void bake() {
        IO.println("Bake for 25 minutes at 350");
    }
    void cut() {
        IO.println("Cutting the pizza into diagonal slices");
    }
    void box() {
        IO.println("Place pizza in official PizzaStore box");
    }
    public String getName() {
        return name;
    }
}
