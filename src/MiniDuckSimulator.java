void main() {
    Duck mallard = new MallardDuck();
    mallard.performQuack();
    mallard.performFly();
    mallard.swim();
    mallard.setFlyBehavior(new FlyWithWings());
    mallard.performFly();
}
