public class ViewVehicles {
    public static void display() {
        VehicleDAO dao = new VehicleDAO();
        dao.showAllVehicles();
    }
}