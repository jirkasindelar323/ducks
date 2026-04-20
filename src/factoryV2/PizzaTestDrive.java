package factoryV2;

public class PizzaTestDrive {
    static void main() {
        //Abstract factory, abstract product; no concrete dependency
        PizzaStore nyStore = new NYPizzaStore();
        PizzaStore chicagoStore = new ChicagoPizzaStore();
        Pizza pizza = nyStore.orderPizza("cheese");
        IO.println("Ethan ordered a " + pizza.getName() + "\n");
        pizza = chicagoStore.orderPizza("cheese");
        IO.println("Joel ordered a " + pizza.getName() + "\n");
    }
}
