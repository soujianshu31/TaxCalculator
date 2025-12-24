package tax_cal_app;


import java.util.ArrayList;

public class TaxManager {

    private ArrayList<Property> properties = new ArrayList<>();
    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    private int nextPropertyId = 1;

    public int addProperty(double builtUpArea, double baseValue, int age, boolean inCity) {
        Property p = new Property(nextPropertyId++, builtUpArea, baseValue, age, inCity);
        properties.add(p);
        return p.getId();
    }

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public Property getPropertyById(int id) {
        for (Property p : properties) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public Vehicle getVehicleByReg(String reg) {
        for (Vehicle v : vehicles) {
            if (v.getRegNo().equals(reg)) return v;
        }
        return null;
    }

    public ArrayList<Property> getProperties() {
        return properties;
    }

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    public double getTotalPropertyTax() {
        double sum = 0;
        for (Property p : properties) sum += p.getTax();
        return sum;
    }

    public double getTotalVehicleTax() {
        double sum = 0;
        for (Vehicle v : vehicles) sum += v.getTax();
        return sum;
    }
}
