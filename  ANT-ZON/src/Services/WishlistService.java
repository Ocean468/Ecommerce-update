package Services;

import Modal.Product;
import Repository.Cart_Repo;
import Repository.Product_Repo;
import Repository.Wishlist_repo;

import java.util.List;

public class WishlistService {

    private final Wishlist_repo wishlistRepo = new Wishlist_repo();
    private final Cart_Repo cartRepo = new Cart_Repo();
    private final Product_Repo productRepo = new Product_Repo();

    public boolean addToWishlist(int buyerId, int productId, int companyId) {
        try {
            boolean exists = wishlistRepo.isProductInWishlist(buyerId, productId, companyId);
            if (exists) {
                return false;
            }
            return wishlistRepo.addToWishlist(buyerId, productId, companyId);
        } catch (Exception e) {
            throw new RuntimeException("Error adding to wishlist", e);
        }
    }

    public List<Product> getWishlistByBuyerId(int buyerId) {
        try {
            return wishlistRepo.getWishlistByBuyerId(buyerId);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching wishlist", e);
        }
    }

    public void moveToCartFromWishlist(int index, List<Product> wishlist, int buyerId) throws Exception {
        if (index < 1 || index > wishlist.size()) {
            throw new IllegalArgumentException("Invalid product selection");
        }

        Product product = wishlist.get(index - 1);
        Product actualProduct = productRepo.getProductById(product.getProduct_Id());

        if (actualProduct == null) {
            throw new IllegalArgumentException("Product not found");
        }

        if (cartRepo.isProductInCart(product.getProduct_Id(), product.getCompany_ID(), buyerId)) {
            throw new IllegalStateException("Product already in cart");
        }

        Cart_Service.addToCart(product, product.getCompany_ID(), buyerId, 1);
        wishlistRepo.removeFromWishlist(buyerId, product.getProduct_Id());
    }

    public boolean removeFromWishlist(int index, List<Product> wishlist, int buyerId) {
        if (index < 1 || index > wishlist.size()) {
            throw new IllegalArgumentException("Invalid product selection");
        }

        Product product = wishlist.get(index - 1);
        return wishlistRepo.removeFromWishlist(buyerId, product.getProduct_Id());
    }
}
