package View;

import Constants.Message;
import Modal.Product;
import Util.PrintUtil;

import java.util.List;

public class CartView {

    public void showProductAlreadyInCart() {
        PrintUtil.printMessage(Message.PRODUCT_ALREADY_IN_CART);
    }

    public void showProductAddedToCart() {
        PrintUtil.printMessage(Message.PRODUCT_ADDED_TO_CART);
    }

    public void showCartError(Exception e) {
        PrintUtil.printMessageWithException(Message.CART_ERROR, e);
    }

    public void showEmptyCart() {
        PrintUtil.printMessage(Message.EMPTY_CART);
    }

    public void showCartItems(List<Product> cartItems, int furnitureCatId, int eventSubCatId) {
        PrintUtil.printMessage(Message.CART_UPPER_FRAME);
        int index = 1;
        for (Product p : cartItems) {
            double originalPrice = p.getProduct_Price();
            double discountedPrice = originalPrice;

            String name = p.getProduct_Name().toLowerCase();
            boolean isLaptop = name.contains("dell 7640") || name.contains("lenovo 5540");
            boolean isEventFurniture = (p.getCategory_ID() == furnitureCatId && p.getSub_cat_ID() == eventSubCatId);

            double discount = 0.0;
            if (isLaptop) discount += 2.5;
            if (isEventFurniture) discount += 2.5;

            discountedPrice = originalPrice - (originalPrice * discount / 100.0);

            System.out.printf("║ %-3d ║ %-23s ║ %-10.2f ║ %-12.2f ║ %-8d ║ %-54s ║%n",
                    index++,
                    p.getProduct_Name(),
                    originalPrice,
                    discountedPrice,
                    p.getProduct_Quantity(),
                    p.getProduct_Description());
        }
        PrintUtil.printMessage(Message.CART_LOWER_FRAME);
    }

    public void showChoiceInput() {
        PrintUtil.printMessage(Message.CART_CHOICE_INPUT);
    }

    public void showInvalidChoice() {
        PrintUtil.printMessage(Message.INVALID_CHOICE);
    }

    public void showProductRemoved() {
        PrintUtil.printMessage(Message.PRODUCT_REMOVED_CART);
    }

    public void showQuantityUpdated() {
        PrintUtil.printMessage(Message.QUANTITY_UPDATED);
    }

    public void showOrderPlaced(String productName, int qty) {
        PrintUtil.printMessage("✔ Order placed for: " + productName + " (Qty: " + qty + ")");
    }

    public void showOrderSuccessful() {
        PrintUtil.printMessage(Message.ORDER_SUCCESSFUL);
    }

    public void showNoValidProductsPurchased() {
        PrintUtil.printMessage(Message.NO_VALID_PRODUCTS_PURCHASED);
    }

    public void showErrorFetchingCart(Exception e) {
        PrintUtil.printMessageWithException(Message.ERROR_FETCHING_CART, e);
    }

    public void showErrorFetchingCategory(Exception e) {
        PrintUtil.printMessageWithException(Message.ERROR_FETCHING__CATEGORY_AND_SUBCAT, e);
    }
}
