package com.bowlfullbuddies.bowlfullbuddies.controller.user;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.bowlfullbuddies.bowlfullbuddies.entity.admin.Product;

class UserProductControllerPriceTest {

    @Test
    void mapsMrpToPublicPriceAndDoesNotExposeCostPrice() {
        Product product = new Product();
        product.setMrp(434.0);
        product.setCostPrice(45678.0);

        var response = new UserProductController(null).convertToDTO(product);

        assertEquals(434.0, response.getMrp());
        assertEquals(434.0, response.getPrice());
    }
}
