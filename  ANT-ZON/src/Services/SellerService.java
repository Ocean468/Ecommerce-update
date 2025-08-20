package Services;

import Modal.Company;
import Repository.Register_Seller_Repo;
import Repository.Seller_Repo;

import java.util.Scanner;

public class SellerService {

    public static int loginSeller(Scanner inputScanner) {
        try {
            System.out.println("Enter Username:");
            String username = inputScanner.nextLine().trim();

            System.out.println("Enter Password:");
            String password = inputScanner.nextLine().trim();

            Seller_Repo sellerRepo = new Seller_Repo();
            return sellerRepo.getSellerId(username, password);
        } catch (Exception e) {
            throw new RuntimeException("Login failed due to DB error", e);
        }
    }

    public static boolean registerSeller(Scanner inputScanner, String role, Company company) {
        try {
            Register_Seller_Repo registerRepo = new Register_Seller_Repo();
            return registerRepo.REGISTER_SELLER(inputScanner, role, company);
        } catch (Exception e) {
            throw new RuntimeException("Seller registration failed", e);
        }
    }
}
