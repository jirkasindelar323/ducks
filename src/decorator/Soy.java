package decorator;

public class Soy extends CondimentDecorator{

    Beverage beverage;

    public Soy(Beverage beverage) {
        this.beverage = beverage;
    }
    public String getSize() {
        return beverage.getSize();
    }

    public String getDescription() {
        return beverage.getDescription() + ",Soy";
    }

    public double cost() {
        return costBySize() + beverage.cost();
    }

    private double costBySize(){
        return switch (getSize()) {
            case "venti" -> 0.10;
            case "tall" -> 0.20;
            case "grande" -> 0.15;
            default -> throw new IllegalArgumentException("wrong size");
        };
    }
}
