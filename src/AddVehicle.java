import java.util.Scanner;

public class AddVehicle {
    public static void addNew() {
        Scanner sc = new Scanner(System.in);
        VehicleDAO dao = new VehicleDAO();

        System.out.print("Enter Vehicle Number (e.g. AB-123): ");
        String vNum = sc.nextLine();
        System.out.print("Enter Type (Bus/Truck/Van): ");
        String type = sc.nextLine();
        System.out.print("Enter Owner Name: ");
        String owner = sc.nextLine();
        System.out.print("Enter Route: ");
        String route = sc.nextLine();

        if (dao.addVehicle(vNum, type, owner, route)) {
            System.out.println("✅ Vehicle Added Successfully");
        } else {
            System.out.println("❌ Failed to Add Vehicle");
        }
    }
}