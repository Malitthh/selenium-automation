package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Iterator;
import org.test.data.LoginSheet;
import org.test.data.LoginSheet.RefusedLogin;
import org.test.data.Risk;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(parallel = true)
    public Iterator<RefusedLogin> refusedLogins() {
        return LoginSheet.refusedLogins().iterator();
    }

    @Test(
            groups = {Risk.LOGIN, "smoke"},
            description = "A customer with a valid login gets into the shop")
    public void customerLogsIn() {
        var products = shop().openLogin().login(config().username(), config().password());

        assertThat(products.products()).isNotEmpty();
    }

    @Test(
            groups = Risk.LOGIN,
            dataProvider = "refusedLogins",
            description = "A wrong login is refused, and the message says why")
    public void wrongLoginIsRefused(RefusedLogin login) {
        var loginPage = shop().openLogin().submit(login.username(), login.password());

        assertThat(loginPage.error()).isEqualTo(login.expectedError());
    }
}
