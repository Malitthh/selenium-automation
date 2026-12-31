package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;

import org.test.pages.PG_Products;
import org.test.util.files.ConfigDataProvider;
import org.testng.annotations.Test;

/** Login with the user from config.properties. */
public class TC_Config_Login extends BaseTest {

	@Test(description = "The user from the config file can log in")
	public void configUserCanLogIn() {
		PG_Products products = openLoginPage()
				.login(ConfigDataProvider.getUsername(), ConfigDataProvider.getPassword());

		assertThat(products.getTitle()).isEqualTo("Products");
		assertThat(products.getProductNames()).hasSize(6);
	}
}
