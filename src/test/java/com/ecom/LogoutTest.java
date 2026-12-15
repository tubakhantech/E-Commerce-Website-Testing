package com.ecom;

import com.ecommerce.User;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest {

    @Test
    public void successfulLogout() {
        boolean result = User.logout(true);
        Assert.assertTrue(result);
    }

    @Test
    public void logoutWithoutLogin() {
        boolean result = User.logout(false);
        Assert.assertFalse(result);
    }
}
