package dao;

import db.db2;
import java.sql.*;

public class CustomerDAO {

    // Add Customer
    public void addCustomer(String name, String phone,
                            String email, String city) {

        String sql =
        "INSERT INTO Customer(customer_name,phone,email,city) VALUES(?,?,?,?)";

        try (Connection con = db2.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.setString(4, city);

            ps.executeUpdate();

            System.out.println("Customer Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Customers
    public void viewCustomers() {

        String sql = "SELECT * FROM Customer";

        try (Connection con = db2.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                    rs.getInt("customer_id") + " | " +
                    rs.getString("customer_name") + " | " +
                    rs.getString("phone") + " | " +
                    rs.getString("city")
                );

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Customer
    public void deleteCustomer(int customerId) {

        String sql = "DELETE FROM Customer WHERE customer_id=?";

        try (Connection con = db2.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Deleted Successfully");
            } else {
                System.out.println("Customer Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}