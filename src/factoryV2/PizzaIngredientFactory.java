package factoryV2;
/*
    The Abstract Factory Pattern provides an interface
    for creating families of related or dependent objects
    without specifying their concrete classes.

    An Abstract Factory provides an interface for a family of products.
    In our case it’s all the things we need to make a pizza

    By writing code that uses this
    interface, we decouple our
    code from the actual factory
    that creates the products.
    That allows us to implement
    a variety of factories that
    produce products meant for
    different contexts – such as
    different regions, different
    operating systems, or
    different look and feels.
*/
public interface PizzaIngredientFactory {
    public Dough createDough();
    public Sauce createSauce();
    public Cheese createCheese();
    public Veggies[] createVeggies();
    public Pepperoni createPepperoni();
    public Clams createClam();
}
