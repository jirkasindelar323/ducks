package strategy;

public class FlyRocketPowered implements FlyBehavior {

    public void performFly() {
        IO.println("I'm flying with rocket!");
    }
}
