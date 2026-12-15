
package com.ecom;
import com.ecommerce.Logout;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest {

    @Test
    public void successfulLogout() {
        boolean result = Logout.logout(true);
        Assert.assertTrue(result);
    }

    @Test
    public void logoutWithoutLogin() {
        boolean result = Logout.logout(false);
        Assert.assertFalse(result);
    }
}
