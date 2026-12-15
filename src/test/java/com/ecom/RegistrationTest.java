
package com.ecom;

import com.ecommerce.User;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest {

    @Test
    public void validRegistration() {
        boolean result = User.register(
            "Tuba", "tuba@gmail.com", "tuba123"
        );
        Assert.assertTrue(result);
    }

    @Test
    public void emptyName() {
        boolean result = User.register(
            "", "tuba@gmail.com", "tuba123"
        );
        Assert.assertFalse(result);
    }

    @Test
    public void invalidEmail() {
        boolean result = User.register(
            "Tuba", "tubagmail.com", "tuba123"
        );
        Assert.assertFalse(result);
    }

    @Test
    public void emptyEmail() {
        boolean result = User.register(
            "Tuba", "", "tuba123"
        );
        Assert.assertFalse(result);
    }

    @Test
    public void shortPassword() {
        boolean result = User.register(
            "Tuba", "tuba@gmail.com", "123"
        );
        Assert.assertFalse(result);
    }

    @Test
    public void existingEmail() {
        boolean result = User.register(
            "Tuba", "existing@gmail.com", "tuba123"
        );
        Assert.assertFalse(result);
    }
}
