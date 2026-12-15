
package com.ecom;
import com.ecommerce.Login;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    @BeforeMethod
    public void openBrowser() {
        System.out.println("Opening browser...");
    }

    @Test
    public void validLogin() {
        boolean result = Login.login("admin", "1234");
        Assert.assertTrue(result);
    }

    @Test
    public void invalidUsername() {
        boolean result = Login.login("user", "1234");
        Assert.assertFalse(result);
    }

    @Test
    public void invalidPassword() {
        boolean result = Login.login("admin", "wrong");
        Assert.assertFalse(result);
    }

    @Test
    public void emptyUsername() {
        boolean result = Login.login("", "1234");
        Assert.assertFalse(result);
    }

    @Test
    public void emptyPassword() {
        boolean result = Login.login("admin", "");
        Assert.assertFalse(result);
    }

    @Test
    public void nullUsername() {
        boolean result = Login.login(null, "1234");
        Assert.assertFalse(result);
    }

    @AfterMethod
    public void closeBrowser() {
        System.out.println("Closing browser...");
    }
}
