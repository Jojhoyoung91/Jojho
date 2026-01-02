package application;

import java.util.Locale;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

import inventory.Product;
import inventory.Customer;
import inventory.Order;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.UK);
        Scanner sc = new Scanner(System.in);

        List<Product> productList = new ArrayList<>();
        List<Customer> customerList = new ArrayList<>();
        List<Order> orderList = new ArrayList<>();

        int mainChoice;

        do {
            // Main Menu
            System.out.println("\n=========== MAIN MENU ===========");
            System.out.println("1. Manage Products");
            System.out.println("2. Manage Customers");
            System.out.println("3. Manage Orders");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            mainChoice = sc.nextInt();
            sc.nextLine(); // Consume the leftover newline

            switch (mainChoice) {
                case 1:
                    manageProducts(sc, productList);
                    break;

                case 2:
                    manageCustomers(sc, customerList);
                    break;

                case 3:
                    manageOrders(sc, productList);
                    break;

                case 4:
                    System.out.println("\nExiting system...");
                    break;

                default:
                    System.out.println("\nInvalid option. Try again.");
            }

        } while (mainChoice != 4);

        sc.close();
    }

	// Sub-menu for managing products
    public static void manageProducts(Scanner sc, List<Product> list) {
        int productChoice;
        boolean managingProducts = true;

        while (managingProducts) {
            System.out.println("\n======= PRODUCT MENU =======");
            System.out.println("1. Add a new product");
            System.out.println("2. View/Edit Product information");
            System.out.println("3. View all products");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose an option: ");

            productChoice = sc.nextInt();
            sc.nextLine(); // Consume the leftover newline

            switch (productChoice) {
                case 1:
                    addProduct(sc, list);
                    break;

                case 2:
                    updateProductInfo(sc, list);
                    break;

                case 3:
                    listProducts(list);
                    break;

                case 4:
                	managingProducts = false;
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }

        } 
        sc.close();
    }

    
    // Method to add a product
    public static void addProduct(Scanner sc, List<Product> list) {
        int productid;
        Product existingProduct;

        do {
            System.out.print("Provide a stock number: ");
            productid = sc.nextInt();
            existingProduct = null;

            for (Product p : list) {
                if (p.getProductid() == productid) {
                    existingProduct = p;
                    break;
                }
            }

            if (existingProduct != null) {
                System.out.println("This stock number already exists. Try again.");
            }

        } while (existingProduct != null);
        
        sc.nextLine(); // consume leftover newline

        System.out.print("Release date YYYYMMDD: ");
        String releaseDate = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Platform: ");
        String platform = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();
        
        System.out.print("Enter current stock");
        Integer stock = sc.nextInt();

        list.add(new Product(productid, releaseDate, name, platform, price, stock));
        System.out.println("Product added successfully!");
    }

    // Method to remove a product
    public static void removeProduct(Scanner sc, List<Product> list) {
        if (list.isEmpty()) {
            System.out.println("The inventory is empty...");
            return;
        }

        int productid;
        Product existingProduct;

        do {
            System.out.print("Confirm ProductID: ");
            productid = sc.nextInt();

            existingProduct = null;
            for (Product p : list) {
                if (p.getProductid() == productid) {
                    existingProduct = p;
                    break;
                }
            }
                        if (existingProduct == null) {
                            System.out.println("This stock number does not exist. Try again.");
                        }

                    } while (existingProduct == null);

                    list.remove(existingProduct);
                    System.out.println("Product removed successfully!");
                }

                // Method to update product info create methods for editing features and for sub-menu
    public static void updateProductInfo(Scanner sc, List<Product> list) {
        if (list.isEmpty()) {
            System.out.println("The inventory is empty...");
            return;
        }

        Product existingProduct = null;

        // Loop until a valid product is found
        while (existingProduct == null) {
            System.out.print("Enter Product ID: ");
            int productId = sc.nextInt();
            sc.nextLine(); // Consume the leftover newline

            // Search for the product in the list
            for (Product p : list) {
                if (p.getProductid() == productId) {
                    existingProduct = p;
                    break;
                }
            }

            if (existingProduct == null) {
                System.out.println("This ID does not exist. Please try again.");
            } else {
                System.out.println("Current product details: " + existingProduct);
            }
        }

        boolean updatingProductInfo = true;

        // Submenu for editing product details
        while (updatingProductInfo) {
            System.out.println("\n=== Edit Product Details ===");
            System.out.println("1. Edit Name");
            System.out.println("2. Edit Release Date");
            System.out.println("3. Edit Platform");
            System.out.println("4. Edit Price");
            System.out.println("5. Create a Stock Order");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choose an option: ");

            int productEditChoice = sc.nextInt();
            sc.nextLine(); // Consume the leftover newline

            switch (productEditChoice) {
                case 1:
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();
                    existingProduct.setName(newName);
                    System.out.println("Product name updated successfully!");
                    break;

                case 2:
                    System.out.print("Enter new release date (YYYYMMDD): ");
                    String newReleaseDate = sc.nextLine();
                    existingProduct.setReleaseDate(newReleaseDate);
                    System.out.println("Product release date updated successfully!");
                    break;

                case 3:
                    System.out.print("Enter new platform: ");
                    String newPlatform = sc.nextLine();
                    existingProduct.setPlatform(newPlatform);
                    System.out.println("Product platform updated successfully!");
                    break;

                case 4:
                    System.out.print("Enter new price: £");
                    double newPrice = sc.nextDouble();
                    sc.nextLine(); // Consume the leftover newline
                    existingProduct.setPrice(newPrice);
                    System.out.println("Product price updated successfully!");
                    break;
                case 5:
                	System.out.print("Set Total Stock");
                	Integer newStock = sc.nextInt();
                	sc.nextLine ();
                	existingProduct.setStock(newStock);
                	System.out.print("Stock added");
                case 6:
                	removeProduct(sc,list);
                	break;

                case 7:
                    System.out.println("Returning to main menu...");
                    updatingProductInfo = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    	// Method to list all products
                public static void listProducts(List<Product> list) {
                    if (list.isEmpty()) {
                        System.out.println("The inventory is empty...");
                        return;
                    }

                    System.out.println("\n===== List of Products =====");
                    for (Product p : list) {
                        System.out.println(p);
                    }
                }

                // Menu for managing customers
                public static void manageCustomers(Scanner sc, List<Customer> list) {
                    int customerChoice;
                    boolean managingCustomers = true;

                    while(managingCustomers){
                        System.out.println("\n======= Customer Menu =======");
                        System.out.println("1. Add a new customer");
                        System.out.println("2. View/Edit customer details");
                        System.out.println("3. Existing Customers");
                        System.out.println("4. Back to main menu");
                        System.out.print("Choose an option: ");

                        customerChoice = sc.nextInt();

                        switch (customerChoice) {
                            case 1:
                                addCustomer(sc, list);
                                break;


                            case 2:
                                editCustomerDetails(sc, list);
                                break;

                            case 3:
                                viewCustomer(list);
                                break;

                            case 4:
                            	managingCustomers = false;
                            	System.out.println ("Back to Main Menu");

                            default:
                                System.out.println("Invalid option. Try again.");
                        }

                    } 
                    
                }
                //Method to add new customer
                private static void addCustomer(Scanner sc, List<Customer> list) {
					int customerid;
			        Customer existingCustomer;

			        do {
			            System.out.print("Provide a CustomerID ");
			            customerid = sc.nextInt();
			            existingCustomer = null;

			            for (Customer c : list) {
			                if (c.getCustomerid() == customerid) {
			                    existingCustomer = c;
			                    break;
			                }
			            }

			            if (existingCustomer != null) {
			                System.out.println("This CustomerID already exists. Try again.");
			            }

			        } while (existingCustomer != null);

			        sc.nextLine(); // consume leftover newline

			      
			        System.out.print("First Name: ");
			        String firstName = sc.nextLine();
			       
			        System.out.print("Last Name:");
			        String lastName = sc.nextLine();
			        
			        System.out.print("Birthday YYYYMMDD: ");
			        String birthday = sc.nextLine();

			        System.out.print("Phone Numnber");
			        String phoneNumber = sc.nextLine();


			        list.add(new Customer(customerid, firstName,lastName, birthday, phoneNumber));
			        System.out.println("Product added successfully!");
			    }                	
                
                //Method to view all customers
                private static void viewCustomer(List<Customer> list) {
					if (list.isEmpty()) {
	                        System.out.println("You have no customers");
	                        return;
	                    }

	                    System.out.println("\n===== Customers =====");
	                    for (Customer c : list) {
	                        System.out.println(c);
	                    }                }
//Method to edit customer details
                private static void editCustomerDetails(Scanner sc, List<Customer> list) {
                    if (list.isEmpty()) {
                        System.out.println("The inventory is empty...");
                        return;
                    }

                    int customerid;
                    Customer existingCustomer = null;

                    // Find customer by ID
                    while (existingCustomer == null) {
                        System.out.print("Enter CustomerID: ");
                        customerid = sc.nextInt();
                        sc.nextLine(); // consume newline

                        for (Customer c : list) {
                            if (c.getCustomerid() == customerid) {
                                existingCustomer = c;
                                break;
                            }
                        }

                        if (existingCustomer == null) {
                            System.out.println("This CustomerID does not exist. Try again.");
                        } else {
                            System.out.println("Current customer details: " + existingCustomer);
                        }
                    }

                    boolean updatingCustomerInfo = true;

                    // Submenu for editing customer info
                    while (updatingCustomerInfo) {
                        System.out.println("\n=== Edit Customer Details ===");
                        System.out.println("1. Edit Birthday");
                        System.out.println("2. Edit Phone Number");
                        System.out.println("3. Remove Customer");
                        System.out.println("4. Back to Customer Menu");
                        System.out.print("Choose an option: ");

                        int customerEditChoice = sc.nextInt();
                        sc.nextLine(); // consume newline

                        switch (customerEditChoice) {

                            case 1:
                                System.out.print("Enter new birthday (YYYYMMDD): ");
                                String newBirthday = sc.nextLine();
                                existingCustomer.setBirthday(newBirthday);
                                System.out.println("Birthday updated successfully!");
                                break;

                            case 2:
                                System.out.print("Enter new phone number: ");
                                String newPhoneNumber = sc.nextLine();
                                existingCustomer.setPhoneNumber(newPhoneNumber);
                                System.out.println("Phone number updated successfully!");
                                break;

                            case 3:
                                list.remove(existingCustomer);
                                System.out.println("Customer removed successfully!");
                                updatingCustomerInfo = false; // exit after removal
                                break;

                            case 4:
                                System.out.println("Returning to Customer Menu...");
                                updatingCustomerInfo = false;
                                break;

                            default:
                                System.out.println("Invalid option. Try again.");
                        }
                    }
                }

			// Method for Managing Orders
                public static void manageOrders(Scanner sc, List<Order> list) {
                    int orderChoice;
                    Order existingOrder;
                    Product existingProduct;
                    boolean managingOrders = true;

                    while (managingOrders) {
                        System.out.println("\n=== Order Menu ===");
                        System.out.println("1. Create a Stock Order");
                        System.out.println("2. View/Edit Order details");
                        System.out.println("3. Existing Orders");
                        System.out.println("4. Back to main menu");
                        System.out.print("Choose an option: ");

                        orderChoice = sc.nextInt();

                        switch (orderChoice) {
                            case 1:
                                createOrder(sc, list);
                                break;

                            case 2:
                                viewOrder(sc, list);
                                break;

                            case 3:
                                displayAllOrders(sc, list);
                                break;

                            case 4:
                                managingOrders = false;
                                System.out.println("Back to Main Menu");
                                break;

                            default:
                                System.out.println("Invalid option. Try again.");
                        }
                    }
                }


                private static void createOrder(Scanner sc, List<Order> list) {
                	int orderid;
                
                    Order existingOrder;
                	Product existingProduct;
                	Product stock;
                	do {
                        System.out.print("Provide an order number ");
                        orderid = sc.nextInt();
                        existingOrder = null;

                        for (Order o : list) {
                            if (o.getOrderId() == orderid) {
                                existingOrder = o;
                                break;
                            }
                        }

                        if (existingOrder != null) {
                            System.out.println("This stock number already exists. Try again.");
                        }

                    } while (existingOrder != null);
                    
                    sc.nextLine(); // consume leftover newline

                    System.out.print("Today's date");
                    Integer orderDate = sc.nextInt();

                    System.out.print("Enter ProductId");
                    Integer productid = sc.nextInt();
                    
                    if (existingProduct == null) {
                    	int quantity;
                    	System.out.print("Current stock" + stock + ":");
                    	Integer quantity = sc.nextInt();

                    } else {
                    	System.out.print(" ProductID doesn't exist");
                    }

                    list.add(new Order(orderid, orderDate,quantity));
                    System.out.println("Product added successfully!");
                }
			}

////Previous Method
////                	Product existingProduct;
////                  
////                	System.out.print("Enter Product ID for the order: ");
////                    int productId = sc.nextInt();
////                    sc.nextLine(); // Consume newline
////                    
////                    
//
//                    while() (Product p : list) {
//                        if (p.getProductid() == productId) {
//                            existingproduct = p;
//                            break;
//                        }
//                    }
//
//                    if (existingproduct == null) {
//                        System.out.println("Product ID does not exist. Order cannot be created.");
//                        return;
//                    }
//
//                    System.out.print("Enter quantity: ");
//                    int quantity = sc.nextInt();
//
//                    if (product.getStock() < quantity) {
//                        System.out.println("Insufficient stock. Order cannot be created.");
//                        return;
//                    }
//
//                    System.out.print("Enter today's date (YYYY-MM-DD): ");
//                    String orderDate = sc.nextLine();
//                    System.out.print("Create an order number");
//                    Integer orderId = sc.nextInt();
//
//                    // Create the order
//                    list.add(new Order(order,orderId,orderDate));
//                    System.out.println("Order added successfully!");
//
//                    // Update product stock
//                    product.setStock(product.getStock() - quantity);
//
//                    System.out.println("Order created successfully!");
//                }
//                
//                private static void viewOrder(Scanner sc, List<Product> product, List<Order> order) {
//                    if (order.isEmpty()) {
//                        System.out.println("No orders available.");
//                        return;
//                    }
//
//                    System.out.print("Enter Order ID to view: ");
//                    int orderId = sc.nextInt();
//                    sc.nextLine(); // Consume newline
//
//                    for (Order order : order) {
//                        if (order.getOrderId() == orderId) {
//                            System.out.println(order);
//                            return;
//                        }
//                    }
//
//                    System.out.println("Order ID not found.");
//                }
//
//                private static void displayAllOrders(List<Order> order) {
//                    if (order.isEmpty()) {
//                        System.out.println("No orders available.");
//                        return;
//                    }
//
//                    for (Order existingOrder : order) {
//                        System.out.println(order);
//                    }
//                }
//}