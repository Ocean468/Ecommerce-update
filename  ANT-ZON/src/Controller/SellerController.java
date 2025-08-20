package Controller;

import Constants.Message;
import Modal.Company;
import Services.SellerService;
import View.SellerView;
import java.util.Scanner;

public class SellerController {

    public static void handleSellerFlow(Scanner inputScanner, Company company) {
        try {
            while (true) {
                // Show login menu (View)
                SellerView.showSellerLoginMenu();

                String input = inputScanner.nextLine().trim();

                switch (input.toUpperCase()) {
                    case "A":
                        CompanyController.handleLoginRoles(company, inputScanner);
                        return;
                    case "B":
                        SellerView.showExitMessage();
                        System.exit(0);
                        break;
                    default:
                        try {
                            int option = Integer.parseInt(input);
                            switch (option) {
                                case 1:
                                    int sellerId = SellerService.loginSeller(inputScanner);
                                    if (sellerId != -1) {
                                        SellerView.showLoginSuccess();
                                        ProductController.showSellerMenu(inputScanner, "SELLER", company, sellerId);
                                    } else {
                                        SellerView.showLoginFailed();
                                    }
                                    break;
                                case 2:
                                    boolean isRegistered = SellerService.registerSeller(inputScanner, "SELLER", company);
                                    if (isRegistered) {
                                        SellerView.showSellerAdded();
                                    } else {
                                        SellerView.showRegisterFailed();
                                    }
                                    break;
                                default:
                                    SellerView.showInvalidOption();
                            }
                        } catch (NumberFormatException e) {
                            SellerView.showInvalidInput();
                        }
                }
            }
        } catch (Exception e) {
            SellerView.showInternalError(e);
        }
    }
}
