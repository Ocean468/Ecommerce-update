package View;

import Constants.Message;
import Modal.Company;
import Modal.Product;
import Util.PrintUtil;

import java.util.List;
import java.util.Scanner;

public class AdminView {

    // ====== Login Menu ======
    public static String showLoginMenuAndGetChoice(Scanner scanner) {
        PrintUtil.printMessage(Message.ADMIN_LOGIN_MENU);
        PrintUtil.printMessage(Message.SELECT_OPTION);
        return scanner.nextLine().trim().toUpperCase();
    }

    public static String getUsername(Scanner scanner) {
        System.out.print("Enter Username: ");
        return scanner.nextLine().trim();
    }

    public static String getPassword(Scanner scanner) {
        System.out.print("Enter Password: ");
        return scanner.nextLine().trim();
    }

    public static void showLoginSuccess() {
        PrintUtil.printMessage(Message.ADMIN_LOGIN_SUCCESS);
    }

    public static void showLoginFailed() {
        PrintUtil.printMessage(Message.ADMIN_LOGIN_FAILED);
    }

    public static void showRegistrationResult(boolean success) {
        if (success) {
            PrintUtil.printMessage(Message.ADMIN_REGISTERED_SUCCESS);
        } else {
            PrintUtil.printMessage(Message.ADMIN_REGISTERED_FAILED);
        }
    }

    // ====== Admin Menu ======
    public static String showAdminMenuAndGetChoice(Scanner scanner) {
        PrintUtil.printMessage(Message.ADMIN_MENU_FRAME);
        PrintUtil.printMessage(Message.SELECT_OPTION);
        return scanner.nextLine().trim().toUpperCase();
    }

    // ====== Display Data ======
    public static void showCompanyName(Company company) {
        PrintUtil.printMessage(Message.CURRENT_COMPANY_UPPER);
        System.out.printf("║ Current Company: %-30s║\n", company.getCompany_Name());
        PrintUtil.printMessage(Message.CURRENT_COMPANY_BOTTOM);
    }

    public static void showTotalRevenue(double revenue) {
        PrintUtil.printMessage(Message.TOTAL_REVENUE_FRAME_TOP);
        System.out.printf("║         %-34.2f ║\n", revenue);
        PrintUtil.printMessage(Message.TOTAL_REVENUE_FRAME_BOTTOM);
    }

    public static void showMostLikedProducts(List<Product> likedProducts) {
        PrintUtil.printMessage(Message.MOST_LIKED_FRAME_TOP);
        System.out.printf("║ %-5s ║ %-25s ║\n", "ID", "Product Name");
        PrintUtil.printMessage(Message.MOST_LIKED_FRAME_DIVIDER);

        if (likedProducts.isEmpty()) {
            PrintUtil.printMessage(Message.NO_LIKED_PRODUCT);
        } else {
            for (Product product : likedProducts) {
                System.out.printf("║ %-5d ║ %-25s ║\n",
                        product.getProduct_Id(),
                        product.getProduct_Name());
            }
        }
        PrintUtil.printMessage(Message.MOST_LIKED_FRAME_BOTTOM);
    }

    public static void showBestSellerProducts(List<Product> bestSellers) {
        PrintUtil.printMessage(Message.BEST_SELLERS_FRAME_TOP);
        System.out.printf("║ %-4s║ %-33s║ %-19s║\n", "ID", "Product Name", "Total Sold");
        PrintUtil.printMessage(Message.BEST_SELLERS_FRAME_MIDDLE);

        if (bestSellers.isEmpty()) {
            PrintUtil.printMessage(Message.NO_BEST_SELLERS);
        } else {
            for (Product product : bestSellers) {
                System.out.printf("║ %-4d║ %-33s║ %-19d║\n",
                        product.getProduct_Id(),
                        product.getProduct_Name(),
                        product.getProduct_Quantity());
            }
        }
        PrintUtil.printMessage(Message.BEST_SELLERS_FRAME_BOTTOM);
    }

    public static void showInvalidOption() {
        PrintUtil.printMessage(Message.INVALID_OPTION);
    }
}
