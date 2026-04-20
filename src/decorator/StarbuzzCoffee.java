package decorator;

public class StarbuzzCoffee {
    static void main() {
        Beverage beverage = new Espresso();
        beverage.setSize("venti");
        IO.println(beverage.getDescription()
                + " $" + beverage.cost());
        Beverage beverage2 = new DarkRoast();
        beverage2 = new Mocha(beverage2);
        beverage2 = new Mocha(beverage2);
        beverage2 = new Whip(beverage2);
        IO.println(beverage2.getDescription()
                + " $" + beverage2.cost());
        Beverage beverage3 = new HouseBlend();
        beverage3 = new Soy(beverage3);
        beverage3 = new Mocha(beverage3);
        beverage3 = new Whip(beverage3);
        IO.println(beverage3.getDescription()
                + " $" + beverage3.cost());
    }
}
