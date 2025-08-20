package Services;

import Modal.Category;
import Modal.Company;
import Modal.Product;
import Modal.Sub_Category;
import Repository.Category_Repo;
import Repository.Product_Repo;
import Repository.SubCategory_Repo;

import java.sql.SQLException;
import java.util.List;

public class Product_Service {

    // Fetch seller products
    public static List<Product> getSellerProducts(int sellerId) throws SQLException {
        Product_Repo repo = new Product_Repo();
        return repo.getProductsBySellerId(sellerId);
    }

    // Fetch all categories
    public static List<Category> getAllCategories() throws SQLException {
        Category_Repo repo = new Category_Repo();
        return repo.getAllCategories();
    }

    // Fetch subcategories by category & company
    public static List<Sub_Category> getSubCategoriesByCategory(int categoryId, int companyId) throws SQLException {
        SubCategory_Repo repo = new SubCategory_Repo();
        return repo.getSubCategoriesByCategoryId(categoryId, companyId);
    }

    // Add a product
    public static boolean addProduct(Product product) throws SQLException {
        Product_Repo repo = new Product_Repo();
        return repo.addProduct(product);
    }

    // Update a specific product field
    public static boolean updateProductField(int productId, int sellerId, String field, String newValue) throws SQLException {
        Product_Repo repo = new Product_Repo();
        return repo.updateProductField(productId, sellerId, field, newValue);
    }

    // Delete product
    public static boolean deleteProduct(int productId, int sellerId) throws SQLException {
        Product_Repo repo = new Product_Repo();
        return repo.deleteProduct(productId, sellerId);
    }
}
