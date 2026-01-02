package application;

import java.util.Locale;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

import inventory.Product;
import inventory.Customer;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.UK);
        Scanner sc = new Scanner(System.in);

        List<Product> productList = new ArrayList<>();
        List<Customer> customerList = new ArrayList<>();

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

            switch (mainChoice) {
                case 1:
                    manageProducts(sc, productList);
                    break;

                case 2:
                    manageCustomers(sc, customerList);
                    break;

                case 3:
                    manageOrders(sc);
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
            System.out.println("2. Remove a product");
            System.out.println("3. View/Update Product information");
            System.out.println("4. All products");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose an option: ");

            productChoice = sc.nextInt();

            switch (productChoice) {
                case 1:
                    addProduct(sc, list);
                    break;

                case 2:
                    removeProduct(sc, list);
                    break;

                case 3:
                    updateProductinfo(sc, list);
                    break;

                case 4:
                    listProducts(list);
                    break;

                case 5:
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

        list.add(new Product(productid, releaseDate, name, platform, price));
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
            System.out.print("ID: ");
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
    	public static void updateProductinfo(Scanner sc, List<Product> list) {
    		if (list.isEmpty()) {
    			System.out.println("The inventory is empty...");
                        return;
                    }

                    int productid;
                    Product existingProduct;
                    
                    do {
                        System.out.print("ProductID: ");
                        productid = sc.nextInt();

                        existingProduct = null;
                        for (Product p : list) {
                            if (p.getProductid() == productid) {
                                existingProduct = p;
                                break;
                            }
                        }

                        if (existingProduct == null) {
                            System.out.println("This ID does not exist. Try again.");
                        }
                   System.out.println("Current product details: " + existingProduct);
                        

                    
                    
        
                    // Method for sub-menu to edit product information 
                    System.out.print("======Choose and option======");
                    int productEditChoice;
                    boolean updatingProductInfo = true;
                    
                    while (updatingProductInfo) {
                    System.out.println("1.Edit name");
                    System.out.println("2.Edit Release date");
                    System.out.println("3.Edit Platform");
                    System.out.println("4.Edit Price");
                    System.out.println("5.Back to main menu");
                    
                    productEditChoice = sc.nextInt();
                    
                    switch (productEditChoice) {
                    case 1:
                    	updateProductName(sc, list);
                    	break;
                    	
                    case 2:
                    	updateReleaseDate(sc,list);
                        break;
                    case 3:
                    	updatePlatform(sc,list);
                        break;
                    case 4:
                    	updateProductPrice(sc,list);
                        break;
                    case 5:
                    	updatingProductInfo = false;
                    	System.out.print("Returning to main menu");
                    	break;
                    default: 
                    	System.out.println("Invalid option. Try again.");
                    }
                   
                    }
                   
                }
    	
//method to edit product name
    	public static void updateProductName(Scanner sc, List<Product> list) {
    		
    		System.out.print("Update Product name: £ ");
            String newName = sc.nextLine();
            existingProduct.setName(newName);
            System.out.println("Product name updated successfully!");
    	}
//Method to update releaseDate
    	public static void updateReleaseDate(Scanner sc, List<Product> list) {
    		System.out.print("Update Release date: £ ");
    		String newReleaseDate = sc.nextLine();
    		existingProduct.setReleaseDate(newReleaseDate);
    		System.out.println("Product Release date updated successfully!");
    		
    	}
//Method to update platform
    	public static void updatePlatform(Scanner sc, List<Product> list) {
    		System.out.print("Update Plateform: £ ");
            String newPlatform = sc.nextLine();
            existingProduct.setPlatform(newPlatform);
            System.out.println("Product Platform updated successfully!");
    	}
//Method to update Price
    	public static void updateProductPrice(Scanner sc, List<Product> list) {
    	System.out.print("New Price: £ ");
        double newPrice = sc.nextDouble();
        existingProduct.setPrice(newPrice);
        System.out.println("Product price updated successfully!");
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
                        System.out.println("2. Remove Customer");
                        System.out.println("3. Edit customer details");
                        System.out.println("4. Existing Customers");
                        System.out.println("5.Customer Lookup");
                        System.out.println("6. Back to main menu");
                        System.out.print("Choose an option: ");

                        customerChoice = sc.nextInt();

                        switch (customerChoice) {
                            case 1:
                                addCustomer(sc, list);
                                break;

                            case 2:
                                removeCustomer(sc, list);
                                break;

                            case 3:
                                editCustomerDetails(sc, list);
                                break;

                            case 4:
                                viewCustomer(list);
                                break;

                            case 5:
                                customerLookup(sc,list);
                                break;
                            case 6:
                            	managingCustomers = false;
                            	System.out.println ("Back to Main Menu");

                            default:
                                System.out.println("Invalid option. Try again.");
                        }

                    } 
                    
                }
                private static void editCustomerDetails(Scanner sc, List<Customer> list) {
					// TODO Auto-generated method stub
					
				}
// Method to add customer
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

			        System.out.print("Birthday YYYYMMDD: ");
			        String birthday = sc.nextLine();

			        System.out.print("First Name: ");
			        String firstName = sc.nextLine();
			       
			        System.out.print("Last Name:");
			        String lastName = sc.nextLine();

			        System.out.print("Phone Numnber");
			        String phoneNumber = sc.nextLine();


			        list.add(new Customer(customerid, birthday, firstName,lastName,phoneNumber));
			        System.out.println("Product added successfully!");
			    }
					
// Method to remove customer by ID number//
				private static void removeCustomer(Scanner sc, List<Customer> list) {
					if (list.isEmpty()) {
				            System.out.println("The inventory is empty...");
				            return;
				        }

				        int customerid;
				        Customer existingCustomer;

				        do {
				            System.out.print("CustomerID: ");
				            customerid = sc.nextInt();

				            existingCustomer = null;
				            for (Customer c : list) {
				                if (c.getCustomerid() == customerid) {
				                    existingCustomer = c;
				                    break;
				                }
				            }
				                        if (existingCustomer == null) {
				                            System.out.println("This CustomerID does not exist. Try again.");
				                        }

				                    } while (existingCustomer == null);

				                    list.remove(existingCustomer);
				                    System.out.println("Customer removed successfully!");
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
	                    }
					
				}
//Method to view a single customer
				private static void customerLookup(Scanner sc, List<Customer> list) {
                    if (list.isEmpty()) {
                        System.out.println("The inventory is empty...");
                        return;
                    }

                    int customerid;
                    Customer existingCustomer;

                    do {
                        System.out.print("ID: ");
                        customerid = sc.nextInt();

                        existingCustomer = null;
                        for (Customer c : list) {
                            if (c.getCustomerid() == customerid) {
                                existingCustomer = c;
                                break;
                            }
                        }

                        if (existingCustomer == null) {
                            System.out.println("This CustomerID does not exist. Try again.");
                        } else {
                            System.out.println("Current product details: " + existingCustomer);
                        }

                    } while (existingCustomer == null);
					
				}

				// Placeholder for managing orders
                public static void manageOrders(Scanner sc) {
                    System.out.println("\nOrder management coming soon...");
                }
            }
