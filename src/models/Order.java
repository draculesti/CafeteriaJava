package models;

import interfaces.Sellable;

import java.util.ArrayList;

public class Order {
    //attributes
    private ArrayList<Product> products;

    public Order() {
        products = new ArrayList<>();
    }

    //methods
    public void addProduct(Product product) {
        products.add(product);
    }

    public void displayOrder() {

        System.out.println("===== ORDER =====");

        for (Product product : products) {
            product.displayInformation();
        }

    }

    public double calculateTotal() {

        double total = 0;

        for (Product product : products) {

            if (product instanceof Sellable) {
                total += ((Sellable) product).calculateFinalPrice();
            }

        }

        return total;
    }

    public int getProductCount() {
        return products.size();
    }

}
