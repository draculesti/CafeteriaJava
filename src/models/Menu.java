package models;

import java.util.ArrayList;

public class Menu {
    //attributes

    private ArrayList<Product> products;


    public Menu(){
        products = new ArrayList<>();
    }

    //Methods
    public void addProduct (Product product){
        products.add(product);
    }

    public void displayMenu(){
        System.out.println("==== Menu ====");
        for(Product product: products){
            product.displayInformation();
        };
    }

    public Product findProductByName(String name) {

        for (Product product : products) {

            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }

        }

        return null;
    }
}
