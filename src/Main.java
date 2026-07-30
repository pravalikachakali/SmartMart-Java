import java.util.Scanner;
import util.Menu;
import service.SalesService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Menu menu = new Menu();
        SalesService service = new SalesService();

        while (true) {

            menu.displayMenu();

            int choice = sc.nextInt();


            switch (choice) {


                // CUSTOMER MANAGEMENT
                case 1:

                    System.out.println("\n----- CUSTOMER MANAGEMENT -----");
                    System.out.println("1. Add Customer");
                    System.out.println("2. View Customers");
                    System.out.println("3. Delete Customer");
                    System.out.print("Enter Choice: ");

                    int c = sc.nextInt();
                    sc.nextLine();


                    switch(c) {


                        case 1:

                            System.out.print("Enter Customer Name: ");
                            String name = sc.nextLine();


                            System.out.print("Enter Phone: ");
                            String phone = sc.nextLine();


                            System.out.print("Enter Email: ");
                            String email = sc.nextLine();


                            System.out.print("Enter City: ");
                            String city = sc.nextLine();


                            service.addCustomer(name, phone, email, city);

                            break;



                        case 2:

                            service.viewCustomers();

                            break;



                        case 3:

                            System.out.print("Enter Customer ID: ");
                            int customerId = sc.nextInt();


                            service.deleteCustomer(customerId);

                            break;



                        default:

                            System.out.println("Invalid Choice");

                    }

                    break;




                // PRODUCT MANAGEMENT
                case 2:

                    System.out.println("\n----- PRODUCT MANAGEMENT -----");
                    System.out.println("1. Add Product");
                    System.out.println("2. View Products");
                    System.out.println("3. Delete Product");
                    System.out.print("Enter Choice: ");


                    int p = sc.nextInt();
                    sc.nextLine();


                    switch(p) {


                        case 1:

                            System.out.print("Enter Product Name: ");
                            String pname = sc.nextLine();


                            System.out.print("Enter Category: ");
                            String category = sc.nextLine();


                            System.out.print("Enter Price: ");
                            double price = sc.nextDouble();


                            System.out.print("Enter Stock: ");
                            int stock = sc.nextInt();


                            service.addProduct(
                                    pname,
                                    category,
                                    price,
                                    stock
                            );

                            break;




                        case 2:

                            service.viewProducts();

                            break;




                        case 3:

                            System.out.print("Enter Product ID: ");
                            int productId = sc.nextInt();


                            service.deleteProduct(productId);

                            break;




                        default:

                            System.out.println("Invalid Choice");

                    }

                    break;





                // CREATE ORDER
                case 3:

                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();


                    int orderId = service.createOrder(customerId);


                    char ch;


                    do {


                        System.out.print("Enter Product ID: ");
                        int productId = sc.nextInt();


                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();


                        System.out.print("Enter Price: ");
                        double itemPrice = sc.nextDouble();


                        service.addOrderItem(
                                orderId,
                                productId,
                                quantity,
                                itemPrice
                        );


                        System.out.print("Add Another Product (Y/N): ");

                        ch = sc.next().charAt(0);



                    } while(ch == 'Y' || ch == 'y');



                    service.printInvoice(orderId);


                    break;





                // PRINT INVOICE
                case 4:

                    System.out.print("Enter Order ID: ");

                    int invoiceId = sc.nextInt();


                    service.printInvoice(invoiceId);


                    break;





                // VIEW ORDERS
                case 5:

                    service.viewOrders();

                    break;





                // TOTAL SALES
                case 6:

                    service.totalSales();

                    break;





                // EXIT
                case 7:

                    System.out.println("Thank You for Visiting SmartMart!");

                    sc.close();

                    System.exit(0);





                default:

                    System.out.println("Invalid Choice!");

            }

        }

    }

}