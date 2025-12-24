package tax_cal_app;

public class Vehicle {

    private String regNo;
    private String brand;
    private int maxVelocity;
    private int seats;
    private int type; 
    private double purchaseCost;
    private double tax;

    public Vehicle(String regNo, String brand, int maxVelocity, int seats, int type, double purchaseCost) {
        this.regNo = regNo;
        this.brand = brand;
        this.maxVelocity = maxVelocity;
        this.seats = seats;
        this.type = type;
        this.purchaseCost = purchaseCost;
    }

    public String getRegNo() {
        return regNo;
    }

    public double getTax() {
        return tax;
    }

    public void calculateTax() {
        double pct = 0.10;
        if (type == 2) pct = 0.11;
        if (type == 3) pct = 0.12;

        tax = maxVelocity + seats + (purchaseCost * pct);
    }

    public String getTypeString() {
        if (type == 1) return "PETROL";
        if (type == 2) return "DIESEL";
        return "CNG";
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-10s | %-5d | %-4d | %-7s | %-10.2f | %-10.2f",
                regNo, brand, maxVelocity, seats, getTypeString(), purchaseCost, tax);
    }
}

