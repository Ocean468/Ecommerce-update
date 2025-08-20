package Controller;

import Constants.Message;
import Modal.Company;
import Services.Company_Services;
import View.CompanyView;

import java.sql.SQLException;
import java.util.*;

public class CompanyController {

    public static void startCompanySelection(Scanner inputscanner) throws SQLException {
        List<Company> companies = Company_Services.getAllCompanies();

        if (companies.isEmpty()) {
            CompanyView.printNoCompanyFound();
            return;
        }

        // Show companies via View
        Map<Integer, Company> map = CompanyView.displayCompanies(companies);

        while (true) {
            CompanyView.promptSelectOption();
            String input = inputscanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "A":
                    new ApplicationController().run();
                    break;
                case "B":
                    CompanyView.printExitMessage();
                    System.exit(0);
                    break;
                default:
                    try {
                        int choice = Integer.parseInt(input);
                        if (map.containsKey(choice)) {
                            Company selectedCompany = map.get(choice);
                            handleLoginRoles(selectedCompany, inputscanner);
                        } else {
                            CompanyView.printInvalidInput();
                        }
                    } catch (NumberFormatException e) {
                        CompanyView.printInvalidInput();
                    }
            }
        }
    }

    public static void handleLoginRoles(Company company, Scanner inputscanner) throws SQLException {
        CompanyView.printRoleSelection();
        CompanyView.promptSelectOption();

        String input = inputscanner.nextLine().trim();

        switch (input.toUpperCase()) {
            case "A":
                startCompanySelection(inputscanner);
                break;
            case "B":
                CompanyView.printExitMessage();
                System.exit(0);
                break;
            default:
                try {
                    int role = Integer.parseInt(input);
                    switch (role) {
                        case 1:
                            BuyerController.handleBuyerFlow(inputscanner, company);
                            break;
                        case 2:
                            SellerController.handleSellerFlow(inputscanner, company);
                            break;
                        case 3:
                            Admin_Controller.handleAdminFlow(inputscanner, company);
                            break;
                        default:
                            CompanyView.printInvalidRoleSelection();
                    }
                } catch (NumberFormatException e) {
                    CompanyView.printInvalidInput();
                }
        }
    }
}
