import java.util.Scanner;

public class VehicleView {

    private final VehicleService service = new VehicleService();
    private final Scanner sc = new Scanner(System.in);

    public void menu() {

        while (true) {
            System.out.println("\n--- Vehicle Tracking System ---");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. View Vehicles");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Vehicle ID: ");
                    String id = sc.nextLine();
                    System.out.print("Owner Name: ");
                    String owner = sc.nextLine();
                    System.out.print("Vehicle Type: ");
                    String type = sc.nextLine();

                    if (service.addVehicle(id, owner, type))
                        System.out.println("Vehicle added successfully!");
                    else
                        System.out.println("Failed to add vehicle.");
                    break;

                case 2:
                    System.out.print("Vehicle ID to exit: ");
                    String exitId = sc.nextLine();

                    if (service.exitVehicle(exitId))
                        System.out.println("Vehicle exited successfully!");
                    else
                        System.out.println("Vehicle not found or already exited.");
                    break;

                case 3:
                    System.out.println("ID | Owner | Type | Entry Time | Exit Time");
                    service.showAllVehicles();
                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
