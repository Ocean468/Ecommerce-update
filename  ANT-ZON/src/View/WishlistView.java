package View;

import Constants.Message;
import Modal.Product;
import Util.PrintUtil;

import java.util.List;

public class WishlistView {

    public void showProductAdded() {
        PrintUtil.printMessage(Message.PRODUCT_ADDED_TO_WISHLIST);
    }

    public void showProductAlreadyExists() {
        PrintUtil.printMessage(Message.PRODUCT_EXISTS_IN_WISHLIST);
    }

    public void showErrorAdding(Exception e) {
        PrintUtil.printMessageWithException(Message.WISHLIST_ADD_ERROR, e);
    }

    public void showWishlist(List<Product> wishlist) {
        PrintUtil.printMessage(Message.WISHLIST_UPPER_FRAME);

        int index = 1;
        for (Product p : wishlist) {
            System.out.printf("║ %-3d ║ %-20s ║ %-8.2f ║ %-8d ║ %-50s ║\n",
                    index++, p.getProduct_Name(), p.getProduct_Price(), p.getProduct_Quantity(), p.getProduct_Description());
        }

        PrintUtil.printMessage(Message.WISHLIST_LOWER_FRAME);
        PrintUtil.printMessage(Message.CHOOSE_OPTION);
    }

    public void showEmptyWishlist() {
        PrintUtil.printMessage(Message.EMPTY_WISHLIST);
    }

    public void askProductIndex() {
        PrintUtil.printMessage(Message.SELECT_PRODUCT_INDEX);
    }

    public void showMovedToCart() {
        PrintUtil.printMessage(Message.PRODUCT_ADDED_TO_CART);
    }

    public void showRemoved() {
        PrintUtil.printMessage(Message.WISHLIST_PRODUCT_REMOVED);
    }

    public void showFailedRemove() {
        PrintUtil.printMessage(Message.FAILED_REMOVED_PRODUCT_FROM_WISHLIST);
    }

    public void showErrorViewing(Exception e) {
        PrintUtil.printMessageWithException(Message.ERROR_VIEWING_WISHLIST, e);
    }

    public void showErrorCart(Exception e) {
        PrintUtil.printMessageWithException(Message.CART_ERROR, e);
    }

    public void showErrorRemoving(Exception e) {
        PrintUtil.printMessageWithException(Message.WISHLIST_REMOVE_ERROR, e);
    }

    public void showInvalidOption() {
        PrintUtil.printMessage(Message.INVALID_OPTION);
    }

    public void showInvalidNumber(Exception e) {
        PrintUtil.printMessageWithException(Message.VALID_NUMBER, e);
    }
}
