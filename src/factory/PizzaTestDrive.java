package factory;

public class PizzaTestDrive {
    static void main() {
        PizzaStore nyStore = new NYPizzaStore();
        PizzaStore chicagoStore = new ChicagoPizzaStore();
        PizzaStore californiaStore = new CaliforniaPizzaStore();
        Pizza pizza = nyStore.orderPizza("cheese");
        IO.println("Ethan ordered a " + pizza.getName() + "\n");
        pizza = chicagoStore.orderPizza("cheese");
        IO.println("Joel ordered a " + pizza.getName() + "\n");
        pizza = californiaStore.orderPizza("cheese");
        IO.println("Jirik ordered a " + pizza.getName() + "\n");
    }
}
