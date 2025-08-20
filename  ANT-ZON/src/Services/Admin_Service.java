package Services;

import Modal.Company;
import Modal.Product;
import Repository.Admin_Repo;

import java.util.List;

public class Admin_Service {

    public static int loginAdmin(String username, String password, int companyId) {
        return Admin_Repo.validateAdminLogin(username, password, companyId);
    }

    public static boolean registerAdmin(String username, String password, int companyId) {
        return Admin_Repo.registerNewAdmin(username, password, companyId);
    }

    public static double getTotalRevenue(int companyId) {
        return Admin_Repo.fetchTotalRevenue(companyId);
    }

    public static List<Product> getMostLikedProducts(int companyId) {
        return Admin_Repo.fetchMostLikedProducts(companyId);
    }

    public static List<Product> getBestSellerProducts(int companyId) {
        return Admin_Repo.fetchBestSellerProducts(companyId);
    }
}
