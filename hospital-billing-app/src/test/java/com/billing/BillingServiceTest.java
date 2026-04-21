package com.billing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BillingServiceTest {

    BillingService service = new BillingService();

    @Test
    void testServiceChargeAccuracy() {
        PatientBill bill = new PatientBill(500, 1000, 2, 300);

        double total = service.calculateTotalBill(bill);

        // Expected calculation
        double subtotal = 500 + (1000 * 2) + 300; // 2800
        double expected = subtotal + (subtotal * 0.1) + (subtotal * 0.05);

        assertEquals(expected, total, 0.01);
    }

    @Test
    void testInvalidDays() {
        PatientBill bill = new PatientBill(500, 1000, -1, 300);

        assertThrows(IllegalArgumentException.class, () -> {
            service.calculateTotalBill(bill);
        });
    }

    @Test
    void testZeroValues() {
        PatientBill bill = new PatientBill(0, 0, 0, 0);

        double total = service.calculateTotalBill(bill);
        assertEquals(0, total);
    }
}