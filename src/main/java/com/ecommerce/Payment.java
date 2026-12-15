
package com.ecommerce;

public class Payment {

    public static boolean makePayment(String paymentMethod,
                                      double amount) {

        if (paymentMethod == null || paymentMethod.isEmpty()) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        return paymentMethod.equalsIgnoreCase("UPI") ||
               paymentMethod.equalsIgnoreCase("Card") ||
               paymentMethod.equalsIgnoreCase("Cash");
    }
}
