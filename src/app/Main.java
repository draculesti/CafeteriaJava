package app;

import models.Drinks;
import models.Food;
import models.Menu;
import models.Order;

public class Main {
    public static void main(String[] args) {

        Drinks coffee = new Drinks(
                "Coffee", 45, true,
                "Medium", false);

        Drinks latte = new Drinks(
                "Latte", 60, true,
                "Large", false);

        Drinks icedTea = new Drinks(
                "Iced Tea", 50, true,
                "Small", true);

        Food sandwich = new Food(
                "Sandwich", 80, true,
                false, 500);

        Food salad = new Food(
                "Salad", 70, true,
                true, 250);

        Food muffin = new Food(
                "Muffin", 40, true,
                true, 320);

        Menu menu = new Menu();

        menu.addProduct(coffee);
        menu.addProduct(latte);
        menu.addProduct(icedTea);
        menu.addProduct(sandwich);
        menu.addProduct(salad);
        menu.addProduct(muffin);

        menu.displayMenu();

        Order order = new Order();

        order.addProduct(coffee);
        order.addProduct(latte);
        order.addProduct(salad);
        order.addProduct(muffin);

        order.displayOrder();

        System.out.println("Products in order: " + order.getProductCount());
        System.out.println("Total: $" + order.calculateTotal());

    }

}
