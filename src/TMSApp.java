import java.util.Scanner;

public class TMSApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Transport Management System ---");
            System.out.println("1. Add New Vehicle");
            System.out.println("2. View All Vehicles");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    AddVehicle.addNew();
                    break;
                case 2:
                    ViewVehicles.display();
                    break;
                case 3:
                    System.out.println("Exiting System... Bye! 👋");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}