package factory;
//the creator classess: PizzaStore, NYPizzaStore, ChicagoPizzaStore
public abstract class PizzaStore {

    //framework that ties the store and the pizza creation together
    //=>quality control
    public Pizza orderPizza(String type) {
        Pizza pizza;
        pizza = createPizza(type);
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();
        return pizza;
    }

    //Allowing the subclasses to decide - this method acts as a factory.
    /*
    A factory method handles object creation and encapsulates it in
    a subclass. This decouples the client code in the superclass from
    the object creation code in the subclass.

    A factory method isolates the client (the
    code in the superclass, like orderPizza())
    from knowing what kind of concrete
    Product is actually created.
    */
    abstract Pizza createPizza(String type);
}
