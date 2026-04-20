package factoryV2;

//the product classes: Pizza, NYStyleCheesePizza
public abstract class Pizza {
    String name;
    Dough dough;
    Sauce sauce;
    Veggies[] veggies;
    Cheese cheese;
    Pepperoni pepperoni;
    Clams clam;

    abstract void prepare();

    void bake() {
        IO.println("Bake for 25 minutes at 350");
    }
    void cut() {
        IO.println("Cutting the pizza into diagonal slices");
    }
    void box() {
        IO.println("Place pizza in official PizzaStore box");
    }
    void setName(String name) {
        this.name = name;
    }
    String getName() {
        return name;
    }
    public String toString() {
        return "piizzzaaa";
    }
}
