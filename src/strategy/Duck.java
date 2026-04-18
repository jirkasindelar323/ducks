package strategy;

public abstract class Duck {
    /*
    The Strategy Pattern defines a family of algorithms,
    encapsulates each one, and makes them interchangeable.
    Strategy lets the algorithm vary independently from
    clients that use it. (client: strategy.Duck; family of algorithms: strategy.FlyBehavior)
    */
    protected FlyBehavior flyBehavior;
    protected QuackBehavior quackBehavior;

    public abstract void display();

    public void swim(){
        IO.println("All ducks swim, even decoys!");
    }

    public void performFly(){
        flyBehavior.performFly();
    }

    public void performQuack(){
        quackBehavior.performQuack();
    }

    public void setFlyBehavior(FlyBehavior flyBehavior){
        this.flyBehavior=flyBehavior;
    }

    public void setQuackBehavior(QuackBehavior quackBehavior){
        this.quackBehavior=quackBehavior;
    }
}
