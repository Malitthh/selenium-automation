package org.test.data;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.test.model.OrderTotals;
import org.test.model.Product;

/** What an order must cost. The tests work this out themselves, so they don't trust the sums of the shop. */
public final class PriceRules {

    private static final BigDecimal TAX_RATE = new BigDecimal("0.08");
    private static final int CENTS = 2;

    private PriceRules() {}

    public static OrderTotals totalsFor(List<Product> products) {
        BigDecimal items = products.stream().map(Product::price).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal tax = items.multiply(TAX_RATE).setScale(CENTS, RoundingMode.HALF_UP);
        return new OrderTotals(items, tax, items.add(tax));
    }
}
