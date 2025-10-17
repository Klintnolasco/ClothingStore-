package app2c;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ClothingStoreApp {

    public static class Customer {
        private final int customer_id;
        private final String first_name;
        private final String last_name;
        private final String email;
        private final String password_hash;
        private final String address;

        public Customer(int customer_id, String first_name, String last_name, String email, String password_hash, String address) {
            this.customer_id = customer_id;
            this.first_name = first_name;
            this.last_name = last_name;
            this.email = email;
            this.password_hash = password_hash;
            this.address = address;
        }

        public int getCustomer_id() {
            return customer_id;
        }

        public String getFirst_name() {
            return first_name;
        }

        public String getEmail() {
            return email;
        }
        
       
        @Override
        public String toString() {
            return "ID: " + customer_id + ", Name: " + first_name + " " + last_name + ", Email: " + email;
        }
    }

    public static class Product {
        private int product_id;
        private String product_name;
        private String description;
        private double price;
        private int stock_quantity;
        private int supplier_id;

        public Product(int product_id, String product_name, String description, double price, int stock_quantity, int supplier_id) {
            this.product_id = product_id;
            this.product_name = product_name;
            this.description = description;
            this.price = price;
            this.stock_quantity = stock_quantity;
            this.supplier_id = supplier_id;
        }

        public int getProduct_id() {
            return product_id;
        }

        public String getProduct_name() {
            return product_name;
        }

        public double getPrice() {
            return price;
        }

        public int getStock_quantity() {
            return stock_quantity;
        }

        public void setStock_quantity(int stock_quantity) {
            this.stock_quantity = stock_quantity;
        }
        
        public String toString() {
            return "ID: " + product_id + ", Name: " + product_name + ", Price: $" + price + ", Stock: " + stock_quantity;
        }
    }

    public static class Order {
        private int order_id;
        private Date order_date;
        private double total_amount;
        private int customer_id;
        private String shipping_address;
        private String status;
        private List<Order_Item> items;

        public Order(int order_id, Date order_date, double total_amount, int customer_id, String shipping_address, String status, List<Order_Item> items) {
            this.order_id = order_id;
            this.order_date = order_date;
            this.total_amount = total_amount;
            this.customer_id = customer_id;
            this.shipping_address = shipping_address;
            this.status = status;
            this.items = items;
        }

        public int getOrder_id() {
            return order_id;
        }

        public double getTotal_amount() {
            return total_amount;
        }

        public int getCustomer_id() {
            return customer_id;
        }
        
        public String toString() {
            return "Order ID: " + order_id + ", Customer ID: " + customer_id + ", Total: $" + total_amount + ", Status: " + status;
        }
    }

    public static class Order_Item {
        private int order_id;
        private int product_id;
        private int quantity;
        private double price_at_time_of_purchase;

        public Order_Item(int order_id, int product_id, int quantity, double price_at_time_of_purchase) {
            this.order_id = order_id;
            this.product_id = product_id;
            this.quantity = quantity;
            this.price_at_time_of_purchase = price_at_time_of_purchase;
        }

        public int getOrder_id() {
            return order_id;
        }

        public int getProduct_id() {
            return product_id;
        }
        
        public String toString() {
            return "Order ID: " + order_id + ", Product ID: " + product_id + ", Qty: " + quantity;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int response;
        
        ArrayList<Customer> customers = new ArrayList<>();
        ArrayList<Product> products = new ArrayList<>();
        ArrayList<Order> orders = new ArrayList<>();
        
        products.add(new Product(101, "Blue T-Shirt", "Cotton casual tee", 19.99, 50, 1));
        products.add(new Product(102, "Denim Jeans", "Slim fit denim", 49.99, 30, 2));

    do{ 
        
        System.out.println("WELCOME TO THE CLOTHING STORE SYSTEM!");
        System.out.println("What do you feel like doing today?");
        System.out.println("1. Customer Management");
        System.out.println("2. Product Management");
        System.out.println("3. Order Management");
        System.out.println("4. Exit System");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        
        
            switch(choice){
                case 1:
                    System.out.println("--- CUSTOMER MANAGEMENT ---");
                    System.out.println("1. Register New Customer");
                    System.out.println("2. View All Customers");
                    System.out.print("Enter Action: ");
                    int action1 = sc.nextInt();
                        
                        switch(action1){
                            case 1:
                                int id = customers.size() + 1;
                                System.out.println("New Customer ID: " + id);
                                sc.nextLine(); 
                                System.out.print("Enter First Name: ");
                                String fname = sc.nextLine();
                                System.out.print("Enter Last Name: ");
                                String lname = sc.nextLine();
                                System.out.print("Enter Email: ");
                                String email = sc.nextLine();
                                System.out.print("Enter Password Hash (simple): ");
                                String pass = sc.nextLine();
                                System.out.print("Enter Address: ");
                                String address = sc.nextLine();
                                
                                customers.add(new Customer(id, fname, lname, email, pass, address));
                                System.out.println("Customer Registered: " + customers.get(customers.size() - 1).getFirst_name());
                                
                                break;
                            case 2:
                                System.out.println("--- ALL CUSTOMERS ---");
                                if(customers.isEmpty()){
                                    System.out.println("No customers registered.");
                                } else {
                                    for(Customer c : customers){
                                        System.out.println(c);
                                    }
                                }
                                break;
                            default:
                                System.out.println("INVALID ACTION");
                        }
                    break;
                case 2:
                    System.out.println("--- PRODUCT MANAGEMENT ---");
                    System.out.println("1. View All Products");
                    System.out.println("2. Update Stock Quantity");
                    System.out.print("Enter Action: ");
                    int action2 = sc.nextInt();
                    
                        switch(action2){
                            case 1:
                                System.out.println("--- AVAILABLE PRODUCTS ---");
                                for(Product p : products){
                                    System.out.println(p);
                                }
                                break;
                            case 2:
                                System.out.print("Enter Product ID to update: ");
                                int pid = sc.nextInt();
                                System.out.print("Enter NEW stock quantity: ");
                                int newStock = sc.nextInt();
                                
                                boolean found = false;
                                for(Product p : products){
                                    if(p.getProduct_id() == pid){
                                        p.setStock_quantity(newStock);
                                        System.out.println("Stock updated for: " + p.getProduct_name());
                                        found = true;
                                        break;
                                    }
                                }
                                if(!found){
                                    System.out.println("Product ID not found.");
                                }
                                break;
                            default:
                                System.out.println("INVALID ACTION");
                        }
                    break;
                case 3:
                    System.out.println("--- ORDER MANAGEMENT ---");
                    System.out.println("1. Create New Order");
                    System.out.println("2. View All Orders");
                    System.out.print("Enter Action: ");
                    int action3 = sc.nextInt();
                    
                        switch(action3){
                            case 1:
                                System.out.println("Order creation logic would go here.");
                                break;
                            case 2:
                                System.out.println("--- ALL ORDERS ---");
                                if(orders.isEmpty()){
                                    System.out.println("No orders placed yet.");
                                } else {
                                    for(Order o : orders){
                                        System.out.println(o);
                                    }
                                }
                                break;
                            default:
                                System.out.println("INVALID ACTION");
                        }
                    break;
                case 4:
                    System.out.println("Exiting System. Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("INVALID CHOICE!");
            
            }
        System.out.print("Continue? (1 for Yes, 0 for No): ");
        response = sc.nextInt();
    }while(response == 1);
    
    }
}