package strategy;

public class MuteQuack implements QuackBehavior{

    @Override
    public void performQuack() {
        IO.println("<< silence >>");
    }
}
