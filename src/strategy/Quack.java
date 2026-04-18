package strategy;

public class Quack implements QuackBehavior{
    public void performQuack(){
        IO.println("strategy.Quack... quack... quack");
    }
}
