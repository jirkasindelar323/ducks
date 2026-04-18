package strategy;

public class FlyWithWings implements FlyBehavior{
    @Override
    public void performFly(){
        IO.println("I'm flying!");
    }
}
