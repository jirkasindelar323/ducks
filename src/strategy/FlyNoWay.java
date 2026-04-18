package strategy;

public class FlyNoWay implements FlyBehavior{
    @Override
    public void performFly(){
        IO.println("I can't fly");
    }
}
