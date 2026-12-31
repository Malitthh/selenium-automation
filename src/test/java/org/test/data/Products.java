package org.test.data;

import java.math.BigDecimal;
import org.test.model.Product;

/** Products of the shop with the price a customer must pay for each. */
public final class Products {

    public static final Product BACKPACK = product("Sauce Labs Backpack", "29.99");
    public static final Product BIKE_LIGHT = product("Sauce Labs Bike Light", "9.99");
    public static final Product BOLT_T_SHIRT = product("Sauce Labs Bolt T-Shirt", "15.99");
    public static final Product FLEECE_JACKET = product("Sauce Labs Fleece Jacket", "49.99");
    public static final Product ONESIE = product("Sauce Labs Onesie", "7.99");
    public static final Product RED_T_SHIRT = product("Test.allTheThings() T-Shirt (Red)", "15.99");

    private Products() {}

    private static Product product(String name, String price) {
        return new Product(name, new BigDecimal(price));
    }
}
