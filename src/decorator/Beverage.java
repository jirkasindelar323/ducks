package decorator;

public abstract class Beverage {
    protected String description = "Unknown Beverage";
    protected String size;

    public String getDescription() {
        return description;
    }

    public abstract double cost();

    public void setSize(String size) {
        switch(size){
            case "venti", "tall", "grande": break;
            default: throw new IllegalArgumentException("wrong size");
        }
        this.size = size;
    }

    public String getSize() {
        return size;
    }
}
