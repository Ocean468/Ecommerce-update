package Controller;

import Modal.Company;
import Modal.Product;
import Services.Admin_Service;
import View.AdminView;

import java.util.List;
import java.util.Scanner;

public class Admin_Controller {

    public static void handleAdminFlow(Scanner scanner, Company company) {
        while (true) {
            String choice = AdminView.showLoginMenuAndGetChoice(scanner);

            switch (choice) {
                case "1": // login
                    String username = AdminView.getUsername(scanner);
                    String password = AdminView.getPassword(scanner);

                    int adminId = Admin_Service.loginAdmin(username, password, company.getCompany_Id());
                    if (adminId != -1) {
                        AdminView.showLoginSuccess();
                        showAdminMenu(scanner, company, adminId);
                    } else {
                        AdminView.showLoginFailed();
                    }
                    break;

                case "2": // register
                    String newUser = AdminView.getUsername(scanner);
                    String newPass = AdminView.getPassword(scanner);

                    boolean registered = Admin_Service.registerAdmin(newUser, newPass, company.getCompany_Id());
                    AdminView.showRegistrationResult(registered);
                    break;

                case "B":
                    return; // exit flow
                default:
                    AdminView.showInvalidOption();
            }
        }
    }

    public static void showAdminMenu(Scanner scanner, Company company, int adminId) {
        while (true) {
            String option = AdminView.showAdminMenuAndGetChoice(scanner);

            switch (option) {
                case "1":
                    AdminView.showCompanyName(company);
                    break;

                case "2":
                    double revenue = Admin_Service.getTotalRevenue(company.getCompany_Id());
                    AdminView.showTotalRevenue(revenue);
                    break;

                case "3":
                    List<Product> liked = Admin_Service.getMostLikedProducts(company.getCompany_Id());
                    AdminView.showMostLikedProducts(liked);
                    break;

                case "4":
                    List<Product> best = Admin_Service.getBestSellerProducts(company.getCompany_Id());
                    AdminView.showBestSellerProducts(best);
                    break;

                case "B":
                    return;
                default:
                    AdminView.showInvalidOption();
            }
        }
    }
}
