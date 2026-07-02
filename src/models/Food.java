package models;

import interfaces.Sellable;

public class Food extends Product implements Sellable {
    // attributes

    private boolean vegetarian = false;
    private int calories ;

    public Food(String name, double price, boolean available, boolean vegetarian, int calories) {
        super(name, price, available);
        this.vegetarian = vegetarian;
        this.calories = calories;
    }

    //getters
    public boolean isVegetarian() {
        return vegetarian;
    }

    public int getCalories() {
        return calories;
    }

    //setters

    public void setVegetarian(boolean vegetarian) {
        this.vegetarian = vegetarian;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    @Override
    public double calculateFinalPrice() {

        if (vegetarian) {
            return getPrice() * 0.90;
        }

        return getPrice();
    }

    @Override
    public void displayInformation() {
        super.displayInformation();
        System.out.println("Vegetarian: " + vegetarian);
        System.out.println("Calories: " + calories);
        System.out.println("Final Price: $" + calculateFinalPrice());
        System.out.println("------------------------");
    }

}
