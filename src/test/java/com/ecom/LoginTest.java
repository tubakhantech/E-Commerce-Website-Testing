
package com.ecom;

import com.ecommerce.User;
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
        boolean result = User.login("admin", "1234");
        Assert.assertTrue(result);
    }

    @Test
    public void invalidUsername() {
        boolean result = User.login("user", "1234");
        Assert.assertFalse(result);
    }

    @Test
    public void invalidPassword() {
        boolean result = User.login("admin", "wrong");
        Assert.assertFalse(result);
    }

    @Test
    public void emptyUsername() {
        boolean result = User.login("", "1234");
        Assert.assertFalse(result);
    }

    @Test
    public void emptyPassword() {
        boolean result = User.login("admin", "");
        Assert.assertFalse(result);
    }

    @Test
    public void nullUsername() {
        boolean result = User.login(null, "1234");
        Assert.assertFalse(result);
    }

    @AfterMethod
    public void closeBrowser() {
        System.out.println("Closing browser...");
    }
}
