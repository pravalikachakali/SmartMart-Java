package service;

import dao.CustomerDAO;
import dao.ProductDAO;
import dao.OrderDAO;
import dao.Reportdao;

public class SalesService {

    CustomerDAO customerDAO = new CustomerDAO();
    ProductDAO productDAO = new ProductDAO();
    OrderDAO orderDAO = new OrderDAO();
    Reportdao reportDAO = new Reportdao();



    // Customer

    public void addCustomer(String name, String phone, String email, String city) {
        customerDAO.addCustomer(name, phone, email, city);
    }


    public void viewCustomers() {
        customerDAO.viewCustomers();
    }


    public void deleteCustomer(int customerId) {
        customerDAO.deleteCustomer(customerId);
    }



    // Product

    public void addProduct(String name, String category, double price, int stock) {
        productDAO.addProduct(name, category, price, stock);
    }


    public void viewProducts() {
        productDAO.viewProducts();
    }


    public void deleteProduct(int productId) {
        productDAO.deleteProduct(productId);
    }



    // Order

    public int createOrder(int customerId) {
        return orderDAO.createOrder(customerId);
    }


    public void addOrderItem(int orderId, int productId, int quantity, double price) {
        orderDAO.addOrderItem(orderId, productId, quantity, price);
    }


    public void printInvoice(int orderId) {
        orderDAO.printInvoice(orderId);
    }


    public void deleteOrder(int orderId) {
        orderDAO.deleteOrder(orderId);
    }



    // Reports

    public void viewOrders() {
        reportDAO.viewOrders();
    }


    public void totalSales() {
        reportDAO.totalSales();
    }

}