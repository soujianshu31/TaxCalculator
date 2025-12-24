package tax_cal_app;

public class MainApp {
 
    private static TaxManager manager = new TaxManager();
 
    public static void main(String[] args) {
 
        loginScreen();   
 
        
        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. PROPERTY TAX");
            System.out.println("2. VEHICLE TAX");
            System.out.println("3. TOTAL");
            System.out.println("4. EXIT");
 
            int choice = InputUtil.readInt("Enter choice: ");
 
            switch (choice) {
                case 1 -> propertyMenu();
                case 2 -> vehicleMenu();
                case 3 -> totalMenu();
                case 4 -> {
                    System.out.println("Thanks Visit Again");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
 
 
    private static void loginScreen() {
    	System.out.println("+==============================+");
    	System.out.println("|WELCOME TO TAX CALCULATION APP|"); 
    	System.out.println("+==============================+");
    	System.out.println("PLEASE LOGIN TO CONTINUE");
        while (true) {
            String user = InputUtil.readString("Enter username: ");
            String pass = InputUtil.readString("Enter password: ");
 
            if (user.equals("admin") && pass.equals("admin123")) {
                System.out.println("Login Successful!\n");
                break;
            } else {
                System.out.println("Invalid Credentials! Try Again.\n");
            }
        }
    }
 

 
    private static void propertyMenu() {
        while (true) {
            System.out.println("\n---- PROPERTY MENU ----");
            System.out.println("1. Add Property");
            System.out.println("2. Calculate Property Tax");
            System.out.println("3. Display All Properties");
            System.out.println("4. Back");
 
            int c = InputUtil.readInt("Enter choice: ");
 
            switch (c) {
                case 1 -> addProperty();
                case 2 -> calculatePropertyTax();
                case 3 -> displayProperties();
                case 4 -> { return; }
                default -> System.out.println("Invalid!");
            }
        }
    }
 
    private static void addProperty() {
 
        double base;
        while (true) {
            base = InputUtil.readDouble("Enter base value of land (must be > 0): ");
            if (base > 0) break;
            System.out.println("Base value must be positive and non-zero.");
        }
 
        double built;
        while (true) {
            built = InputUtil.readDouble("Enter built-up area (must be > 0): ");
            if (built > 0) break;
            System.out.println("Built-up area must be positive and non-zero.");
        }
 
        int age;
        while (true) {
            age = InputUtil.readInt("Enter age (years) (must be >= 1): ");
            if (age >= 1) break;
            System.out.println("Age must be >= 1.");
        }
 
        boolean inCity = InputUtil.readYesNo("Is property in city?");
 
        int id = manager.addProperty(built, base, age, inCity);
 
        System.out.println("Property added successfully! ID = " + id);
    }
 
    private static void calculatePropertyTax() {
        int id = InputUtil.readInt("Enter property ID: ");
 
        Property p = manager.getPropertyById(id);
 
        if (p == null) {
            System.out.println("Property not found!");
            return;
        }
 
        p.calculateTax();
        System.out.println("PROPERTY TAX = " + p.getTax());
    }
 
    private static void displayProperties() {
        System.out.println("\nID   | BUILT-UP   | BASE VALUE | AGE | CITY | TAX ");
        System.out.println("----------------------------------------------------");
 
        for (Property p : manager.getProperties()) {
            System.out.println(p);
        }
    }
 
 
 
    private static void vehicleMenu() {
        while (true) {
            System.out.println("\n---- VEHICLE MENU ----");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Calculate Vehicle Tax");
            System.out.println("3. Display All Vehicles");
            System.out.println("4. Back");
 
            int c = InputUtil.readInt("Enter choice: ");
 
            switch (c) {
                case 1 -> addVehicle();
                case 2 -> calculateVehicleTax();
                case 3 -> displayVehicles();
                case 4 -> { return; }
                default -> System.out.println("Invalid!");
            }
        }
    }
 
    private static void addVehicle() {
 
        
        String reg;
        while (true) {
            reg = InputUtil.readString("Enter registration number (4 digits, not 0000): ");
 
            if (!reg.matches("\\d{4}")) {
                System.out.println("Registration must be 4 digits.");
                continue;
            }
 
            if (reg.equals("0000")) {
                System.out.println("0000 is not allowed.");
                continue;
            }
 
            if (manager.getVehicleByReg(reg) != null) {
                System.out.println("This registration number already exists. Enter unique reg number.");
                continue;
            }
 
            break;
        }
 
    
        String brand;
        while (true) {
            brand = InputUtil.readString("Enter brand (text): ");
 
            if (brand.isEmpty()) {
                System.out.println("Brand cannot be empty.");
                continue;
            }
 
            if (!brand.matches(".*[A-Za-z].*")) {
                System.out.println("Brand must contain letters.");
                continue;
            }
 
            break;
        }
 
       
        int vel;
        while (true) {
            vel = InputUtil.readInt("Enter max velocity (kmph) [120 - 300]: ");
 
            if (vel >= 120 && vel <= 300) break;
 
            System.out.println("Velocity must be between 120 and 300.");
        }
 
    
        int seats;
        while (true) {
            seats = InputUtil.readInt("Enter number of seats [2 - 50]: ");
 
            if (seats >= 2 && seats <= 50) break;
 
            System.out.println("Seats must be between 2 and 50.");
        }
 
      
        int type;
        while (true) {
            type = InputUtil.readInt("Type (1-Petrol, 2-Diesel, 3-CNG): ");
 
            if (type >= 1 && type <= 3) break;
 
            System.out.println("Choose 1, 2, or 3.");
        }
 
       
        double cost;
        while (true) {
            cost = InputUtil.readDouble("Enter purchase cost (50000 - 1000000): ");
 
            if (cost >= 50000 && cost <= 1000000) break;
 
            System.out.println("Purchase cost must be between 50,000 and 10,00,000.");
        }
 
        Vehicle v = new Vehicle(reg, brand, vel, seats, type, cost);
        manager.addVehicle(v);
 
        System.out.println("Vehicle added successfully!");
    }
 
    private static void calculateVehicleTax() {
        String reg = InputUtil.readString("Enter registration number: ");
 
        Vehicle v = manager.getVehicleByReg(reg);
 
        if (v == null) {
            System.out.println("Vehicle not found!");
            return;
        }
 
        v.calculateTax();
        System.out.println("VEHICLE TAX = " + v.getTax());
    }
 
    private static void displayVehicles() {
        System.out.println("\nREGNO  | BRAND      | VEL | SEAT | TYPE   | COST       | TAX");
        System.out.println("----------------------------------------------------------------");
 
        for (Vehicle v : manager.getVehicles()) {
            System.out.println(v);
        }
    }
 
   
    
    
    
    
    private static void totalMenu() {
    	 
       
        for (Property p : manager.getProperties()) {
            if (p.getTax() == 0.0) p.calculateTax();
        }
        for (Vehicle v : manager.getVehicles()) {
            if (v.getTax() == 0.0) v.calculateTax();
        }
     
        double pTotal = manager.getTotalPropertyTax();
        double vTotal = manager.getTotalVehicleTax();
        int pCount = manager.getProperties().size();
        int vCount = manager.getVehicles().size();
        double grand = pTotal + vTotal;
     
        System.out.println("\n+------------------------------------------------------+");
        System.out.println("|                      TOTAL TAX                       |");
        System.out.println("+----+----------------+----------+----------------------+");
        System.out.println("| SR |   PARTICULAR   | QUANTITY |         TAX          |");
        System.out.println("+----+----------------+----------+----------------------+");
        System.out.printf ("| %-2d | %-14s | %-8d | %-20.2f |\n", 1, "PROPERTIES", pCount, pTotal);
        System.out.printf ("| %-2d | %-14s | %-8d | %-20.2f |\n", 2, "VEHICLES", vCount, vTotal);
        System.out.println("+----+----------------+----------+----------------------+");
        System.out.printf ("| %-2s | %-14s | %-8d | %-20.2f |\n", "", "TOTAL", (pCount + vCount), grand);
        System.out.println("+------------------------------------------------------+");
    }
     
}