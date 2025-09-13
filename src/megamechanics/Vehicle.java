package megamechanics;

public class Vehicle {
    private int id;
    private String ownerName;
    private String model;
    private String licensePlate;

    public Vehicle(int id, String ownerName, String model, String licensePlate) {
        this.id = id;
        this.ownerName = ownerName;
        this.model = model;
        this.licensePlate = licensePlate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

    @Override
    public String toString() {
        return "ID: " + id + ", Owner: " + ownerName + ", Model: " + model + ", License Plate: " + licensePlate;
    }
} 