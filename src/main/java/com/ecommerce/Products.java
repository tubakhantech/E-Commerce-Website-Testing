
package com.ecommerce;

public class Products {

    public static boolean viewProducts() {
        return true;
    }

    public static boolean searchProduct(String productName) {

        if (productName == null || productName.isEmpty()) {
            return false;
        }

        return productName.equalsIgnoreCase("Laptop") ||
               productName.equalsIgnoreCase("Mobile") ||
               productName.equalsIgnoreCase("Headphones");
    }

    public static double getProductPrice(String productName) {

        if (productName == null) {
            return 0;
        }

        if (productName.equalsIgnoreCase("Laptop")) {
            return 50000;
        }

        if (productName.equalsIgnoreCase("Mobile")) {
            return 20000;
        }

        if (productName.equalsIgnoreCase("Headphones")) {
            return 2000;
        }

        return 0;
    }

    public static boolean addToCart(String productName) {
        return searchProduct(productName);
    }
}
