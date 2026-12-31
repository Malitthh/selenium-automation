package org.test.model;

import java.math.BigDecimal;

/** A product as the shop shows it, in the list, on its own page or in the cart. */
public record Product(String name, BigDecimal price) {}
