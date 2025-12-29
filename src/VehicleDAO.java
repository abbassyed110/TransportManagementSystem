import java.sql.*;

public class VehicleDAO {

    public boolean addVehicle(String vNum, String type, String owner, String route) {
        String sql = "INSERT INTO vehicles(vehicle_number, type, owner_name, route) VALUES (?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, vNum);
            ps.setString(2, type);
            ps.setString(3, owner);
            ps.setString(4, route);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error adding vehicle: " + e.getMessage());
            return false;
        }
    }

    public void showAllVehicles() {
        String sql = "SELECT * FROM vehicles";
        try (Connection con = DBUtil.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n--- Vehicle List ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Number: " + rs.getString("vehicle_number") + 
                                   " | Type: " + rs.getString("type") + 
                                   " | Route: " + rs.getString("route"));
            }
        } catch (Exception e) {
            System.out.println("Error fetching data: " + e.getMessage());
        }
    }
}