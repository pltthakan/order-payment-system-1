package com.hakan.orderpayment.productservice;

import com.hakan.orderpayment.productservice.domain.Product;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;

class ProductServiceUnitTest {
    @Test
    void productCanHoldBasicFields() {
        Product p = new Product();
        p.setName("Test Product");
        p.setPrice(new BigDecimal("10.00"));
        p.setActive(true);
        assertThat(p.getName()).isEqualTo("Test Product");
        assertThat(p.getPrice()).isEqualByComparingTo("10.00");
        assertThat(p.isActive()).isTrue();
    }
}
