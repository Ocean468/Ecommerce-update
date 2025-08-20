package Controller;

import Constants.Message;
import Modal.Company;
import Modal.Product;
import Services.ProductService;
import Util.PrintUtil;

import java.sql.SQLException;
import java.util.*;

public class ProductController {

    private static final ProductService productService = new ProductService();

    /**
     * Start product flow for buyer/seller/admin
     */
    public static void startProductFlow(Scanner inputScanner, Company company) throws SQLException {
        while (true) {
            PrintUtil.printMessage(Message.PRODUCT_MENU);
            String input = inputScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "A": // View all products
                    viewAllProducts(company);
                    break;
                case "B": // Search product
                    searchProduct(inputScanner, company);
                    break;
                case "C": // Add new product
                    addProduct(inputScanner, company);
                    break;
                case "D": // Delete product
                    deleteProduct(inputScanner, company);
                    break;
                case "E": // Back
                    return;
                case "X": // Exit
                    PrintUtil.printMessage(Message.EXIT_MESSAGE);
                    System.exit(0);
                    break;
                default:
                    PrintUtil.printMessage(Message.INVALID_INPUT);
            }
        }
    }

    /**
     * View all products
     */
    private static void viewAllProducts(Company company) throws SQLException {
        List<Product> products = productService.getAllProducts(company);

        if (products.isEmpty()) {
            PrintUtil.printMessage(Message.NO_PRODUCT_FOUND);
            return;
        }

        PrintUtil.printMessage(Message.EXISTING_PRODUCTS);
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            System.out.printf("║ %d. %-20s | Price: %-8.2f | Qty: %-5d ║\n",
                    (i + 1), product.getProductName(), product.getPrice(), product.getQuantity());
        }
        PrintUtil.printMessage(Message.EXISTING_PRODUCT_SEPARATION);
    }

    /**
     * Search product by name
     */
    private static void searchProduct(Scanner inputScanner, Company company) throws SQLException {
        PrintUtil.printMessage(Message.ENTER_PRODUCT_NAME);
        String productName = inputScanner.nextLine().trim();

        Product product = productService.searchProductByName(company, productName);

        if (product == null) {
            PrintUtil.printMessage(Message.PRODUCT_NOT_FOUND);
        } else {
            System.out.printf("║ %-20s | Price: %-8.2f | Qty: %-5d ║\n",
                    product.getProductName(), product.getPrice(), product.getQuantity());
        }
    }

    /**
     * Add new product
     */
    private static void addProduct(Scanner inputScanner, Company company) throws SQLException {
        PrintUtil.printMessage(Message.ENTER_PRODUCT_NAME);
        String name = inputScanner.nextLine().trim();

        PrintUtil.printMessage(Message.ENTER_PRODUCT_PRICE);
        double price = Double.parseDouble(inputScanner.nextLine().trim());

        PrintUtil.printMessage(Message.ENTER_PRODUCT_QTY);
        int qty = Integer.parseInt(inputScanner.nextLine().trim());

        Product product = new Product();
        product.setProductName(name);
        product.setPrice(price);
        product.setQuantity(qty);

        boolean added = productService.addProduct(company, product);
        if (added) {
            PrintUtil.printMessage(Message.PRODUCT_ADDED_SUCCESSFULLY);
        } else {
            PrintUtil.printMessage(Message.PRODUCT_ADDED_FAILED);
        }
    }

    /**
     * Delete product
     */
    private static void deleteProduct(Scanner inputScanner, Company company) throws SQLException {
        PrintUtil.printMessage(Message.ENTER_PRODUCT_NAME);
        String name = inputScanner.nextLine().trim();

        boolean deleted = productService.deleteProduct(company, name);
        if (deleted) {
            PrintUtil.printMessage(Message.PRODUCT_DELETED_SUCCESSFULLY);
        } else {
            PrintUtil.printMessage(Message.PRODUCT_NOT_FOUND);
        }
    }
}
