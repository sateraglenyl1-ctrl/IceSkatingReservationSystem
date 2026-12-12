package model;

public abstract class SkatingPass {

    private String passName;
    private double price;

    public SkatingPass(String passName, double price) {
        this.passName = passName;
        this.price = price;
    }

    public String getPassName() {
        return passName;
    }

    public double getPrice() {
        return price;
    }

    public abstract String getAccessDescription();

    public void displayPassDetails() {
        System.out.println("Pass: " + passName);
        System.out.println("Price: PHP " + price);
        System.out.println("Access: " + getAccessDescription());
    }
}
