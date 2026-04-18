public abstract class Duck {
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
