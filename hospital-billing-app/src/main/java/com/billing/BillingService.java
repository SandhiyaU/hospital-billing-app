package com.billing;

public class BillingService {

    private static final double SERVICE_CHARGE_RATE = 0.1; // 10%
    private static final double GST_RATE = 0.05; // 5%

    public double calculateTotalBill(PatientBill bill) {
        if (bill.getDays() < 0 || bill.getMedicineCost() < 0) {
            throw new IllegalArgumentException("Invalid input values");
        }

        double roomTotal = bill.getRoomChargePerDay() * bill.getDays();
        double subtotal = bill.getConsultationFee() + roomTotal + bill.getMedicineCost();

        double serviceCharge = subtotal * SERVICE_CHARGE_RATE;
        double gst = subtotal * GST_RATE;

        return subtotal + serviceCharge + gst;
    }
}