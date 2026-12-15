
package com.ecom;
import com.ecommerce.Products;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTest {

    @Test
    public void viewProducts() {
        boolean result = Products.viewProducts();
        Assert.assertTrue(result);
    }

    @Test
    public void searchValidProduct() {
        boolean result = Products.searchProduct("Laptop");
        Assert.assertTrue(result);
    }

    @Test
    public void searchInvalidProduct() {
        boolean result = Products.searchProduct("Camera");
        Assert.assertFalse(result);
    }

    @Test
    public void searchEmptyProduct() {
        boolean result = Products.searchProduct("");
        Assert.assertFalse(result);
    }

    @Test
    public void checkProductPrice() {
        double price = Products.getProductPrice("Laptop");
        Assert.assertEquals(price, 50000.0);
    }

    @Test
    public void addProductToCart() {
        boolean result = Products.addToCart("Mobile");
        Assert.assertTrue(result);
    }

    @Test
    public void addInvalidProductToCart() {
        boolean result = Products.addToCart("Camera");
        Assert.assertFalse(result);
    }
}
