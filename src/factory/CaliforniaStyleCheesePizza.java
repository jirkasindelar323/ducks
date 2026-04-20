package factory;

public class CaliforniaStyleCheesePizza extends Pizza {
    public CaliforniaStyleCheesePizza() {
        name = "California Standard Cheese Pizza";
        dough = "Normal Crust Dough";
        sauce = "Normal Tomato Sauce";
        toppings.add("Cheddar Cheese");
    }
    void bake() {
        IO.println("Bake for 21 minutes");
    }
}
