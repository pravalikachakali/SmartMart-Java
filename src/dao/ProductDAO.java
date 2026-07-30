package dao;

import db.db2;
import java.sql.*;

public class ProductDAO {


    // ADD PRODUCT
    public void addProduct(String name,
                           String category,
                           double price,
                           int stock) {

        String sql =
        "INSERT INTO products(product_name, category, price, stock) VALUES(?,?,?,?)";


        try(Connection con = db2.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {


            ps.setString(1, name);
            ps.setString(2, category);
            ps.setDouble(3, price);
            ps.setInt(4, stock);


            ps.executeUpdate();

            System.out.println("Product Added Successfully");


        } catch(Exception e) {

            e.printStackTrace();

        }

    }



    // VIEW PRODUCTS
    public void viewProducts() {

        String sql = "SELECT * FROM products";


        try(Connection con = db2.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {


            System.out.println("\n----- PRODUCT DETAILS -----");


            while(rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("product_id") +
                    " | Name: " + rs.getString("product_name") +
                    " | Category: " + rs.getString("category") +
                    " | Price: " + rs.getDouble("price") +
                    " | Stock: " + rs.getInt("stock")
                );

            }


        } catch(Exception e) {

            e.printStackTrace();

        }

    }



    // DELETE PRODUCT
    public void deleteProduct(int productId) {

        String sql = "DELETE FROM products WHERE product_id=?";


        try(Connection con = db2.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {


            ps.setInt(1, productId);


            int result = ps.executeUpdate();


            if(result > 0) {

                System.out.println("Product Deleted Successfully");

            }
            else {

                System.out.println("Product Not Found");

            }


        } catch(Exception e) {

            e.printStackTrace();

        }

    }

}