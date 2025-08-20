package View;

import Constants.Message;
import Modal.Product;
import Modal.Order;

import java.util.List;

public class BuyerView {

    public void showBuyerMenu() {
        System.out.println(Message.BUYER_MENU);
        System.out.println(Message.SELECT_OPTION);
    }

    public void showLoginMenu() {
        System.out.println(Message.BUYER_LOGIN_MENU);
        System.out.println(Message.SELECT_OPTION);
    }

    public void showExitMessage() {
        System.out.println(Message.EXIT_MESSAGE);
    }

    public void showInvalidOption() {
        System.out.println(Message.INVALID_OPTION);
    }

    public void showInvalidInput() {
        System.out.println(Message.INVALID_INPUT);
    }

    public void showSuccess(String msg) {
        System.out.println(msg);
    }

    public void showError(String msg) {
        System.out.println(msg);
    }

    public void displayProducts(List<Product> products) {
        System.out.println(" Available Products:");
        for (Product p : products) {
            System.out.printf("ID: %-5d | Name: %-20s | Price: %-8.2f | Qty: %-5d | %s%n",
                    p.getProduct_Id(), p.getProduct_Name(), p.getProduct_Price(),
                    p.getProduct_Quantity(), p.getProduct_Description());
        }
    }

    public void displayOrders(List<Order> orders) {
        System.out.println("Your Orders:");
        for (Order o : orders) {
            System.out.printf("OrderID: %-5d | Date: %-20s | Total: %-8.2f | Status: %s%n",
                    o.getOrderId(), o.getOrderDate(), o.getTotalAmount(), o.getStatus());
        }
    }
}
