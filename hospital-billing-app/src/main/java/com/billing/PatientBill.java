package com.billing;

public class PatientBill {
    private double consultationFee;
    private double roomChargePerDay;
    private int days;
    private double medicineCost;

    public PatientBill(double consultationFee, double roomChargePerDay, int days, double medicineCost) {
        this.consultationFee = consultationFee;
        this.roomChargePerDay = roomChargePerDay;
        this.days = days;
        this.medicineCost = medicineCost;
    }

    public double getConsultationFee() { return consultationFee; }
    public double getRoomChargePerDay() { return roomChargePerDay; }
    public int getDays() { return days; }
    public double getMedicineCost() { return medicineCost; }
}