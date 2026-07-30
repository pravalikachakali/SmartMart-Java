package dao;

import db.db2;
import java.sql.*;

public class Reportdao {
    public void viewOrders() {

        String sql =
        "SELECT o.order_id, c.customer_name, o.order_date " +
        "FROM Orders o " +
        "INNER JOIN customer c " +
        "ON o.customer_id = c.customer_id";

        try (Connection con = db2.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("====== ORDER REPORT ======");

            while (rs.next()) {

                System.out.println(
                    "Order ID : " + rs.getInt("order_id") +
                    " | Customer : " + rs.getString("customer_name") +
                    " | Date : " + rs.getDate("order_date")
                );

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void totalSales() {

        String sql =
        "SELECT SUM(quantity * price) AS total FROM Order_Items";

        try (Connection con = db2.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {

                System.out.println("====== SALES REPORT ======");
                System.out.println("Total Sales : " + rs.getDouble("total"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}