package megamechanics;

import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        WorkshopManager manager = new WorkshopManager();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Mega Mechanics Management System ---");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View All Vehicles");
            System.out.println("3. Update Vehicle");
            System.out.println("4. Delete Vehicle");
            System.out.println("5. Add Mechanic");
            System.out.println("6. View All Mechanics");
            System.out.println("7. Update Mechanic");
            System.out.println("8. Delete Mechanic");
            System.out.println("9. Record Service");
            System.out.println("10. View Service Records by Vehicle");
            System.out.println("11. View All Service Records");
            System.out.println("12. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter owner name: ");
                    String owner = scanner.nextLine();
                    System.out.print("Enter vehicle model: ");
                    String model = scanner.nextLine();
                    System.out.print("Enter license plate: ");
                    String plate = scanner.nextLine();
                    manager.addVehicle(owner, model, plate);
                    System.out.println("Vehicle added successfully.");
                    break;
                case 2:
                    List<Vehicle> vehicles = manager.getAllVehicles();
                    if (vehicles.isEmpty()) {
                        System.out.println("No vehicles found.");
                    } else {
                        for (Vehicle v : vehicles) {
                            System.out.println(v);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter vehicle ID to update: ");
                    int updateVid = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new owner name: ");
                    String newOwner = scanner.nextLine();
                    System.out.print("Enter new model: ");
                    String newModel = scanner.nextLine();
                    System.out.print("Enter new license plate: ");
                    String newPlate = scanner.nextLine();
                    if (manager.updateVehicle(updateVid, newOwner, newModel, newPlate)) {
                        System.out.println("Vehicle updated successfully.");
                    } else {
                        System.out.println("Vehicle not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter vehicle ID to delete: ");
                    int deleteVid = scanner.nextInt();
                    scanner.nextLine();
                    if (manager.deleteVehicle(deleteVid)) {
                        System.out.println("Vehicle deleted successfully.");
                    } else {
                        System.out.println("Vehicle not found.");
                    }
                    break;
                case 5:
                    System.out.print("Enter mechanic name: ");
                    String mechName = scanner.nextLine();
                    System.out.print("Enter specialty: ");
                    String specialty = scanner.nextLine();
                    manager.addMechanic(mechName, specialty);
                    System.out.println("Mechanic added successfully.");
                    break;
                case 6:
                    List<Mechanic> mechanics = manager.getAllMechanics();
                    if (mechanics.isEmpty()) {
                        System.out.println("No mechanics found.");
                    } else {
                        for (Mechanic m : mechanics) {
                            System.out.println(m);
                        }
                    }
                    break;
                case 7:
                    System.out.print("Enter mechanic ID to update: ");
                    int updateMid = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new name: ");
                    String newMechName = scanner.nextLine();
                    System.out.print("Enter new specialty: ");
                    String newSpecialty = scanner.nextLine();
                    if (manager.updateMechanic(updateMid, newMechName, newSpecialty)) {
                        System.out.println("Mechanic updated successfully.");
                    } else {
                        System.out.println("Mechanic not found.");
                    }
                    break;
                case 8:
                    System.out.print("Enter mechanic ID to delete: ");
                    int deleteMid = scanner.nextInt();
                    scanner.nextLine();
                    if (manager.deleteMechanic(deleteMid)) {
                        System.out.println("Mechanic deleted successfully.");
                    } else {
                        System.out.println("Mechanic not found.");
                    }
                    break;
                case 9:
                    System.out.print("Enter vehicle ID: ");
                    int vehicleId = scanner.nextInt();
                    System.out.print("Enter mechanic ID: ");
                    int mechanicId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter service date (YYYY-MM-DD): ");
                    String dateStr = scanner.nextLine();
                    System.out.print("Enter service description: ");
                    String desc = scanner.nextLine();
                    LocalDate date = LocalDate.parse(dateStr);
                    if (manager.addServiceRecord(vehicleId, mechanicId, date, desc)) {
                        System.out.println("Service record added successfully.");
                    } else {
                        System.out.println("Service record failed. Check vehicle/mechanic ID.");
                    }
                    break;
                case 10:
                    System.out.print("Enter vehicle ID: ");
                    int vId = scanner.nextInt();
                    scanner.nextLine();
                    List<ServiceRecord> records = manager.getServiceRecordsByVehicleId(vId);
                    if (records.isEmpty()) {
                        System.out.println("No service records found for this vehicle.");
                    } else {
                        for (ServiceRecord r : records) {
                            System.out.println(r);
                        }
                    }
                    break;
                case 11:
                    List<ServiceRecord> allRecords = manager.getAllServiceRecords();
                    if (allRecords.isEmpty()) {
                        System.out.println("No service records found.");
                    } else {
                        for (ServiceRecord r : allRecords) {
                            System.out.println(r);
                        }
                    }
                    break;
                case 12:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
} 