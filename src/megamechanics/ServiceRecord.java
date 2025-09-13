package megamechanics;

import java.time.LocalDate;

public class ServiceRecord {
    private int id;
    private int vehicleId;
    private int mechanicId;
    private LocalDate date;
    private String description;

    public ServiceRecord(int id, int vehicleId, int mechanicId, LocalDate date, String description) {
        this.id = id;
        this.vehicleId = vehicleId;
        this.mechanicId = mechanicId;
        this.date = date;
        this.description = description;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getVehicleId() { return vehicleId; }
    public void setVehicleId(int vehicleId) { this.vehicleId = vehicleId; }
    public int getMechanicId() { return mechanicId; }
    public void setMechanicId(int mechanicId) { this.mechanicId = mechanicId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Service ID: " + id + ", Vehicle ID: " + vehicleId + ", Mechanic ID: " + mechanicId + ", Date: " + date + ", Description: " + description;
    }
} 