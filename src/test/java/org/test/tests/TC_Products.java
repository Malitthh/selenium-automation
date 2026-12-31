package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import org.test.pages.PG_Products;
import org.testng.annotations.Test;

public class TC_Products extends BaseTest {

	@Test(description = "Products can be sorted from low to high price")
	public void sortByPriceLowToHigh() {
		PG_Products products = loginWithConfigUser();
		List<BigDecimal> before = products.getProductPrices();

		products.sortBy("Price (low to high)");

		List<BigDecimal> expected = before.stream().sorted().toList();
		assertThat(before).as("order before sorting").isNotEqualTo(expected);
		assertThat(products.getProductPrices()).isEqualTo(expected);
	}

	@Test(description = "Products can be sorted by name from Z to A")
	public void sortByNameZToA() {
		PG_Products products = loginWithConfigUser();
		List<String> before = products.getProductNames();

		products.sortBy("Name (Z to A)");

		List<String> expected = before.stream().sorted(Comparator.reverseOrder()).toList();
		assertThat(before).as("order before sorting").isNotEqualTo(expected);
		assertThat(products.getProductNames()).isEqualTo(expected);
	}
}
