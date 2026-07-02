package models;

import interfaces.Sellable;

public class Drinks extends Product implements Sellable {
    // attributes
    private String size;
    private boolean cold;

    public Drinks(String name, double price, boolean available, String size, boolean cold) {
        super(name, price, available);
        this.size = size;
        this.cold = cold;
    }
    //getters


    public String getSize() {
        return size;
    }

    public boolean isCold() {
        return cold;
    }

    //setters

    public void setSize(String size) {
        this.size = size;
    }

    public void setCold(boolean cold) {
        this.cold = cold;
    }

    @Override
    public double calculateFinalPrice() {
        if (size.equalsIgnoreCase("Large")) {
            return getPrice() + 15;
        }

        return getPrice();
    }

    @Override
    public void displayInformation() {
        super.displayInformation();
        System.out.println("Size: " + size);
        System.out.println("Cold: " + cold);
        System.out.println("Final Price: $" + calculateFinalPrice());
        System.out.println("------------------------");
    }
}
