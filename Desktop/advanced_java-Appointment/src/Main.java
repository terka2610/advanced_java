import model.AppointmentSystem;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Appointment Management System...");
        System.out.println("========================================");
        
        try {
            // Start the main application
            AppointmentSystem.main(args);
        } catch (Exception e) {
            System.err.println("Error starting the application: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
