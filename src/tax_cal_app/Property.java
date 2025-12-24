package tax_cal_app;



public class Property {

    private int id;
    private double builtUpArea;
    private double baseValue;
    private int age;
    private boolean inCity;
    private double tax;

    public Property(int id, double builtUpArea, double baseValue, int age, boolean inCity) {
        this.id = id;
        this.builtUpArea = builtUpArea;
        this.baseValue = baseValue;
        this.age = age;
        this.inCity = inCity;
    }

    public int getId() {
        return id;
    }

    public double getTax() {
        return tax;
    }

    public void calculateTax() {
        double ageFactor = 1.0 / age;
        double baseTax = builtUpArea * baseValue * ageFactor;

        if (inCity) {
            baseTax += (builtUpArea * 0.05); 
        }

        this.tax = baseTax;
    }

    @Override
    public String toString() {
        return String.format("%-4d | %-10.2f | %-10.2f | %-3d | %-3s | %-10.2f",
                id, builtUpArea, baseValue, age, (inCity ? "Y" : "N"), tax);
    }
}
