package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AppointmentSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static Calendar calendar;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        System.out.println("Welcome to the Appointment Management System!");
        calendar = new Calendar();
        
        while (true) {
            showMainMenu();
        }
    }

    private static void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Patient Login");
        System.out.println("2. Employee Login");
        System.out.println("3. Patient Registration");
        System.out.println("4. Employee Registration");
        System.out.println("5. Exit System");
        System.out.print("Please select: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1:
                patientLogin();
                break;
            case 2:
                employeeLogin();
                break;
            case 3:
                patientRegistration();
                break;
            case 4:
                employeeRegistration();
                break;
            case 5:
                System.out.println("Thank you for using our system. Goodbye!");
                System.exit(0);
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private static void patientLogin() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        Patient patient = calendar.authenticatePatient(username, password);
        if (patient != null) {
            System.out.println("Login successful! Welcome " + patient.getName());
            PatientMenu patientMenu = new PatientMenu();
            patientMenu.menuP(patient, calendar);
        } else {
            System.out.println("Invalid username or password!");
        }
    }

    private static void employeeLogin() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        Employee employee = calendar.authenticateEmployee(username, password);
        if (employee != null) {
            System.out.println("Login successful! Welcome " + employee.getName() + " (" + employee.getRole() + ")");
            EmployeeMenu employeeMenu = new EmployeeMenu();
            employeeMenu.menuE(calendar);
        } else {
            System.out.println("Invalid username or password!");
        }
    }

    private static void patientRegistration() {
        System.out.println("\n=== Patient Registration ===");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        System.out.print("Telephone: ");
        String telephone = scanner.nextLine();

        if (RegistrationService.registerPatient(name, username, password, email, address, telephone)) {
            System.out.println("Registration successful!");
            // Reload data
            calendar = new Calendar();
        } else {
            System.out.println("Registration failed. Please try again.");
        }
    }

    private static void employeeRegistration() {
        System.out.println("\n=== Employee Registration ===");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Role (dentist/assistant/receptionist/administrator): ");
        String role = scanner.nextLine();

        if (RegistrationService.registerEmployee(name, username, password, role)) {
            System.out.println("Registration successful!");
            // Reload data
            calendar = new Calendar();
        } else {
            System.out.println("Registration failed. Please try again.");
        }
    }

    // Helper method for adding appointments
    public static void addAppointment(Patient patient) {
        System.out.println("\n=== Add Appointment ===");
        System.out.print("Please enter appointment date and time (yyyy-MM-dd HH:mm): ");
        String dateTimeStr = scanner.nextLine();
        
        try {
            LocalDateTime dateTime = LocalDateTime.parse(dateTimeStr, formatter);
            
            // Check if it's a future time
            if (dateTime.isBefore(LocalDateTime.now())) {
                System.out.println("Appointment time must be in the future!");
                return;
            }
            
            // Create appointment details (simplified)
            List<Integer> details = new ArrayList<>();
            details.add(1); // Appointment type
            
            if (calendar.addAppointment(patient, dateTime, details)) {
                System.out.println("Appointment added successfully!");
            } else {
                System.out.println("Failed to add appointment!");
            }
            
        } catch (Exception e) {
            System.out.println("Invalid date/time format. Please use yyyy-MM-dd HH:mm format");
        }
    }
}
