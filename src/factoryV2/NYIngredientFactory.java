package factoryV2;
//Provides implementations for products such as Dough, Sauce... by location
public class NYIngredientFactory implements PizzaIngredientFactory{

    public Dough createDough() {
        /*concrete
        factories often implement a 'factory method' to create
        their products*/
        return new ThinCrustDough();
    }
    public Sauce createSauce() {
        return new MarinaraSauce();
    }
    public Cheese createCheese() {
        return new ReggianoCheese();
    }
    public Veggies[] createVeggies() {
        Veggies[] veggies = { new Garlic(), new Onion(), new Mushroom(), new RedPepper() };
        return veggies;
    }
    public Pepperoni createPepperoni() {
        return new SlicedPepperoni();
    }
    public Clams createClam() {
        return new FreshClams();
    }
}
