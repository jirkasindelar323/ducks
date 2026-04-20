package factory;

public class CaliforniaPizzaStore extends PizzaStore{

    Pizza createPizza(String type) {
        if (type.equals("cheese")) {
            return new CaliforniaStyleCheesePizza();
        }
        return null;

    }
}
