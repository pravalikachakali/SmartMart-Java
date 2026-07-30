package dao;

import db.db2;
import java.sql.*;

public class OrderDAO {


    // CREATE ORDER
    public int createOrder(int customerId) {

        int orderId = 0;

        String sql =
        "INSERT INTO Orders(customer_id, order_date) VALUES(?, CURDATE())";


        try(Connection con = db2.getConnection();
            PreparedStatement ps = con.prepareStatement(sql,
                    Statement.RETURN_GENERATED_KEYS)) {


            ps.setInt(1, customerId);

            ps.executeUpdate();


            ResultSet rs = ps.getGeneratedKeys();


            if(rs.next()) {

                orderId = rs.getInt(1);

            }


            System.out.println("Order Created. Order ID: " + orderId);


        } catch(Exception e) {

            e.printStackTrace();

        }


        return orderId;
    }




    // ADD ORDER ITEM
    public void addOrderItem(int orderId,
                             int productId,
                             int quantity,
                             double price) {


        String sql =
        "INSERT INTO Order_Items(order_id, product_id, quantity, price) VALUES(?,?,?,?)";


        try(Connection con = db2.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {


            ps.setInt(1, orderId);
            ps.setInt(2, productId);
            ps.setInt(3, quantity);
            ps.setDouble(4, price);


            ps.executeUpdate();


            System.out.println("Product Added To Order");


        } catch(Exception e) {

            e.printStackTrace();

        }

    }





    // CALCULATE BILL
    public double calculateBill(int orderId) {


        double total = 0;


        String sql =
        "SELECT SUM(quantity * price) AS total " +
        "FROM Order_Items WHERE order_id=?";


        try(Connection con = db2.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {


            ps.setInt(1, orderId);


            ResultSet rs = ps.executeQuery();


            if(rs.next()) {

                total = rs.getDouble("total");

            }


        } catch(Exception e) {

            e.printStackTrace();

        }


        return total;

    }






    // PRINT INVOICE
    public void printInvoice(int orderId) {


        String sql =
        "SELECT p.product_name, oi.quantity, oi.price " +
        "FROM Order_Items oi " +
        "INNER JOIN Products p " +
        "ON oi.product_id=p.product_id " +
        "WHERE oi.order_id=?";


        try(Connection con = db2.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {


            ps.setInt(1, orderId);


            ResultSet rs = ps.executeQuery();


            System.out.println("========== INVOICE ==========");


            while(rs.next()) {


                System.out.println(
                    rs.getString("product_name")
                    + "  Qty: "
                    + rs.getInt("quantity")
                    + "  Price: "
                    + rs.getDouble("price")
                );

            }


            System.out.println(
                "Total Bill: " + calculateBill(orderId)
            );


            System.out.println("=============================");


        } catch(Exception e) {

            e.printStackTrace();

        }

    }






    // DELETE ORDER
    public void deleteOrder(int orderId) {


        try(Connection con = db2.getConnection()) {


            // Delete order items first
            String itemSql =
            "DELETE FROM Order_Items WHERE order_id=?";


            PreparedStatement ps1 =
            con.prepareStatement(itemSql);


            ps1.setInt(1, orderId);

            ps1.executeUpdate();




            // Delete order
            String orderSql =
            "DELETE FROM Orders WHERE order_id=?";


            PreparedStatement ps2 =
            con.prepareStatement(orderSql);


            ps2.setInt(1, orderId);


            int result = ps2.executeUpdate();



            if(result > 0) {

                System.out.println("Order Deleted Successfully");

            }
            else {

                System.out.println("Order ID Not Found");

            }


        } catch(Exception e) {

            e.printStackTrace();

        }

    }

}