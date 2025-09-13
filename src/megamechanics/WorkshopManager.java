package megamechanics;

import java.util.*;
import java.time.LocalDate;

public class WorkshopManager {
    private List<Vehicle> vehicles;
    private List<Mechanic> mechanics;
    private List<ServiceRecord> serviceRecords;
    private int nextVehicleId = 1;
    private int nextMechanicId = 1;
    private int nextServiceId = 1;

    public WorkshopManager() {
        vehicles = new ArrayList<>();
        mechanics = new ArrayList<>();
        serviceRecords = new ArrayList<>();
    }

    // Vehicle management
    public void addVehicle(String ownerName, String model, String licensePlate) {
        vehicles.add(new Vehicle(nextVehicleId++, ownerName, model, licensePlate));
    }

    public List<Vehicle> getAllVehicles() {
        return vehicles;
    }

    public Vehicle getVehicleById(int id) {
        for (Vehicle v : vehicles) {
            if (v.getId() == id) return v;
        }
        return null;
    }

    public boolean updateVehicle(int id, String ownerName, String model, String licensePlate) {
        Vehicle v = getVehicleById(id);
        if (v != null) {
            v.setOwnerName(ownerName);
            v.setModel(model);
            v.setLicensePlate(licensePlate);
            return true;
        }
        return false;
    }

    public boolean deleteVehicle(int id) {
        Vehicle v = getVehicleById(id);
        if (v != null) {
            vehicles.remove(v);
            serviceRecords.removeIf(r -> r.getVehicleId() == id);
            return true;
        }
        return false;
    }

    // Mechanic management
    public void addMechanic(String name, String specialty) {
        mechanics.add(new Mechanic(nextMechanicId++, name, specialty));
    }

    public List<Mechanic> getAllMechanics() {
        return mechanics;
    }

    public Mechanic getMechanicById(int id) {
        for (Mechanic m : mechanics) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public boolean updateMechanic(int id, String name, String specialty) {
        Mechanic m = getMechanicById(id);
        if (m != null) {
            m.setName(name);
            m.setSpecialty(specialty);
            return true;
        }
        return false;
    }

    public boolean deleteMechanic(int id) {
        Mechanic m = getMechanicById(id);
        if (m != null) {
            mechanics.remove(m);
            serviceRecords.removeIf(r -> r.getMechanicId() == id);
            return true;
        }
        return false;
    }

    // Service record management
    public boolean addServiceRecord(int vehicleId, int mechanicId, LocalDate date, String description) {
        Vehicle v = getVehicleById(vehicleId);
        Mechanic m = getMechanicById(mechanicId);
        if (v != null && m != null) {
            serviceRecords.add(new ServiceRecord(nextServiceId++, vehicleId, mechanicId, date, description));
            return true;
        }
        return false;
    }

    public List<ServiceRecord> getServiceRecordsByVehicleId(int vehicleId) {
        List<ServiceRecord> result = new ArrayList<>();
        for (ServiceRecord r : serviceRecords) {
            if (r.getVehicleId() == vehicleId) result.add(r);
        }
        return result;
    }

    public List<ServiceRecord> getAllServiceRecords() {
        return serviceRecords;
    }
} 