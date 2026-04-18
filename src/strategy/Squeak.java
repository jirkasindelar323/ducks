package strategy;

public class Squeak implements QuackBehavior {
    @Override
    public void performQuack() {
        IO.println("strategy.Squeak");
    }
}
