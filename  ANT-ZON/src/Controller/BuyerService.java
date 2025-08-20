package Service;

import Modal.Buyer;
import Modal.Product;
import Modal.Order;
import Repository.BuyerRepository;
import Repository.ProductRepository;
import Repository.OrderRepository;
import View.BuyerView;

import java.sql.SQLException;
import java.util.List;

public class BuyerService {

    private final BuyerRepository buyerRepo;
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;
    private final BuyerView buyerView;

    public BuyerService() {
        this.buyerRepo = new BuyerRepository();
        this.productRepo = new ProductRepository();
        this.orderRepo = new OrderRepository();
        this.buyerView = new BuyerView();
    }

    // Register a new buyer
    public void registerBuyer(Buyer buyer) throws SQLException {
        boolean success = buyerRepo.saveBuyer(buyer);
        if (success) {
            buyerView.showSuccess("Buyer registered successfully!");
        } else {
            buyerView.showError("Failed to register buyer.");
        }
    }

    // Buyer login
    public Buyer loginBuyer(String email, String password) throws SQLException {
        Buyer buyer = buyerRepo.getBuyerByEmailAndPassword(email, password);
        if (buyer != null) {
            buyerView.showSuccess("Login successful. Welcome " + buyer.getName());
        } else {
            buyerView.showError("Invalid email or password.");
        }
        return buyer;
    }

    // Show all products
    public void showAllProducts() throws SQLException {
        List<Product> products = productRepo.getAllProducts();
        if (products.isEmpty()) {
            buyerView.showError("No products available.");
        } else {
            buyerView.displayProducts(products);
        }
    }

    // Place an order
    public void placeOrder(Order order) throws SQLException {
        boolean success = orderRepo.saveOrder(order);
        if (success) {
            buyerView.showSuccess("Order placed successfully!");
        } else {
            buyerView.showError("Failed to place order.");
        }
    }

    // View buyer orders
    public void viewOrders(int buyerId) throws SQLException {
        List<Order> orders = orderRepo.getOrdersByBuyerId(buyerId);
        if (orders.isEmpty()) {
            buyerView.showError("No orders found.");
        } else {
            buyerView.displayOrders(orders);
        }
    }
}
