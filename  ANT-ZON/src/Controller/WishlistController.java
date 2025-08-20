package Controller;

import Modal.Company;
import Modal.Product;
import Services.WishlistService;
import View.WishlistView;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class WishlistController {

    private final WishlistService wishlistService = new WishlistService();
    private final WishlistView wishlistView = new WishlistView();

    // Add product to wishlist
    public void handleAddToWishlist(Product selectedProduct, Company company, int buyerId) {
        try {
            boolean success = wishlistService.addToWishlist(buyerId, selectedProduct.getProduct_Id(), company.getCompany_Id());

            if (success) {
                wishlistView.showProductAdded();
            } else {
                wishlistView.showProductAlreadyExists();
            }
        } catch (Exception e) {
            wishlistView.showErrorAdding(e);
        }
    }

    // View Wishlist and handle user actions
    public void handleViewWishlist(Scanner sc, int buyerId) throws SQLException {
        try {
            List<Product> wishlist = wishlistService.getWishlistByBuyerId(buyerId);

            if (wishlist.isEmpty()) {
                wishlistView.showEmptyWishlist();
                return;
            }

            wishlistView.showWishlist(wishlist);

            String option = sc.nextLine().trim().toUpperCase();
            switch (option) {
                case "A": // Back
                    return;
                case "B": // Add to cart
                    handleAddToCartFromWishlist(sc, wishlist, buyerId);
                    break;
                case "C": // Remove
                    handleRemoveFromWishlist(sc, wishlist, buyerId);
                    break;
                case "D": // Exit to company selection
                    new CompanyController().startCompanySelection(sc);
                    break;
                default:
                    wishlistView.showInvalidOption();
            }
        } catch (Exception e) {
            wishlistView.showErrorViewing(e);
        }
    }

    // Move product from wishlist to cart
    private void handleAddToCartFromWishlist(Scanner sc, List<Product> wishlist, int buyerId) {
        try {
            wishlistView.askProductIndex();
            int index = Integer.parseInt(sc.nextLine().trim());

            wishlistService.moveToCartFromWishlist(index, wishlist, buyerId);
            wishlistView.showMovedToCart();

        } catch (NumberFormatException e) {
            wishlistView.showInvalidNumber(e);
        } catch (Exception e) {
            wishlistView.showErrorCart(e);
        }
    }

    // Remove product from wishlist
    private void handleRemoveFromWishlist(Scanner sc, List<Product> wishlist, int buyerId) {
        try {
            wishlistView.askProductIndex();
            int index = Integer.parseInt(sc.nextLine().trim());

            boolean removed = wishlistService.removeFromWishlist(index, wishlist, buyerId);

            if (removed) {
                wishlistView.showRemoved();
            } else {
                wishlistView.showFailedRemove();
            }
        } catch (NumberFormatException e) {
            wishlistView.showInvalidNumber(e);
        } catch (Exception e) {
            wishlistView.showErrorRemoving(e);
        }
    }
}
