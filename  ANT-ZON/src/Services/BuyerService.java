package Services;

import Modal.Buyer;
import Modal.Product;
import Modal.Order;
import Modal.Company;
import Repository.BuyerRepository;
import Repository.ProductRepository;
import Repository.OrderRepository;
import View.BuyerView;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class BuyerService {

    private final BuyerRepository buyerRepo;
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;

    public BuyerService() {
        this.buyerRepo = new BuyerRepository();
        this.productRepo = new ProductRepository();
        this.orderRepo = new OrderRepository();
    }

    // Buyer login/register flow
    public void handleBuyerLogin(Scanner inputScanner, String role, Company company, BuyerView buyerView) {
        buyerView.showLoginMenu();
    }

    // Register a new buyer
    public void registerBuyer(Buyer buyer, BuyerView buyerView) throws SQLException {
        boolean success = buyerRepo.saveBuyer(buyer);
        if (success) {
            buyerView.showSuccess("Buyer registered successfully!");
        } else {
            buyerView.showError("Failed to register buyer.");
        }
    }

    // Buyer login
    public Buyer loginBuyer(String email, String password, BuyerView buyerView) throws SQLException {
        Buyer buyer = buyerRepo.getBuyerByEmailAndPassword(email, password);
        if (buyer != null) {
            buyerView.showSuccess("Login successful. Welcome " + buyer.getName());
        } else {
            buyerView.showError("Invalid email or password.");
        }
        return buyer;
    }

    // Show all products
    public void showAllProducts(BuyerView buyerView) throws SQLException {
        List<Product> products = productRepo.getAllProducts();
        if (products.isEmpty()) {
            buyerView.showError("No products available.");
        } else {
            buyerView.displayProducts(products);
        }
    }

    // Place an order
    public void placeOrder(Order order, BuyerView buyerView) throws SQLException {
        boolean success = orderRepo.saveOrder(order);
        if (success) {
            buyerView.showSuccess("Order placed successfully!");
        } else {
            buyerView.showError("Failed to place order.");
        }
    }

    // View buyer orders
    public void viewOrders(int buyerId, BuyerView buyerView) throws SQLException {
        List<Order> orders = orderRepo.getOrdersByBuyerId(buyerId);
        if (orders.isEmpty()) {
            buyerView.showError("No orders found.");
        } else {
            buyerView.displayOrders(orders);
        }
    }

    // Browse products (extra functionality like Wishlist add)
    public void browseProducts(Scanner sc, String role, Company company, int buyerId, BuyerView buyerView) throws SQLException {
        showAllProducts(buyerView);
    }
}
