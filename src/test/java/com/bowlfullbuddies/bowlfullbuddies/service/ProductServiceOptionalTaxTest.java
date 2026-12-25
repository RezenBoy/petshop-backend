package com.bowlfullbuddies.bowlfullbuddies.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProductServiceOptionalTaxTest {

    @Test
    void treatsNullAndZeroAsNoOptionalTaxSelection() {
        assertFalse(ProductService.isTaxSelected(null));
        assertFalse(ProductService.isTaxSelected(0L));
        assertTrue(ProductService.isTaxSelected(1L));
    }
}
