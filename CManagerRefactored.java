import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

public class CManagerRefactored {
    private static final Logger logger = Logger.getLogger(CustomerOrderManager.class.getName());

    private List<String> customers;
    private List<String> orders;

    public CManagerRefactored() {
        this.customers = new ArrayList<>();
        this.orders = new ArrayList<>();
    }

    /**
     * Adds a customer to the list.
     * @param name the name of the customer
     */
    public void addCustomer(String name) {
        if (name == null || name.trim().isEmpty()) {
            logger.log(Level.WARNING, "Attempted to add invalid customer name: " + name);
            return;
        }
        customers.add(name);
        logger.log(Level.INFO, "Customer added: " + name);
    }

    /**
     * Adds an order to the list.
     * @param order the order details
     */
    public void addOrder(String order) {
        if (order == null || order.trim().isEmpty()) {
            logger.log(Level.WARNING, "Attempted to add invalid order: " + order);
            return;
        }
        orders.add(order);
        logger.log(Level.INFO, "Order added: " + order);
    }

    /**
     * Processes all orders for a specific customer.
     * Note: In this implementation, all orders are processed as customer-specific association is not maintained.
     * @param customer the customer name
     */
    public void processOrdersForCustomer(String customer) {
        logger.log(Level.INFO, "Processing orders for customer: " + customer);
        for (String order : orders) {
            logger.log(Level.INFO, "Processing order: " + order);
        }
    }

    /**
     * Generates a summary report for customers and orders.
     */
    public void generateReport() {
        logger.log(Level.INFO, "Generating customer and order report");
        logger.log(Level.INFO, "Customer Report:");
        for (String customer : customers) {
            logger.log(Level.INFO, "Customer: " + customer);
        }
        logger.log(Level.INFO, "Order Report:");
        for (String order : orders) {
            logger.log(Level.INFO, "Order: " + order);
        }
    }

    public static void main(String[] args) {
        CManagerRefactored manager = new CManagerRefactored();
        manager.addCustomer("John Doe");
        manager.addCustomer("Jane Smith");
        manager.addOrder("Order1");
        manager.addOrder("Order2");
        manager.processOrdersForCustomer("John Doe");
        manager.generateReport();
    }
}
