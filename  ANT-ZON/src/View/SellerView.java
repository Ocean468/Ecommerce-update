package View;

import Constants.Message;

public class SellerView {

    public static void showSellerLoginMenu() {
        System.out.println(Message.SELLER_LOGIN_MENU);
        System.out.println(Message.SELECT_OPTION);
    }

    public static void showLoginSuccess() {
        System.out.println(Message.LOGIN_SUCCESS);
    }

    public static void showLoginFailed() {
        System.out.println(Message.LOGIN_FAILED);
    }

    public static void showSellerAdded() {
        System.out.println(Message.SELLER_ADDED);
    }

    public static void showRegisterFailed() {
        System.out.println(Message.REGISTER_FAILED);
    }

    public static void showInvalidOption() {
        System.out.println(Message.INVALID_OPTION);
    }

    public static void showInvalidInput() {
        System.out.println(Message.INVALID_INPUT);
    }

    public static void showExitMessage() {
        System.out.println(Message.EXIT_MESSAGE);
    }

    public static void showInternalError(Exception e) {
        System.out.println(Message.INTERNAL_ERROR + " " + e.getMessage());
    }
}
