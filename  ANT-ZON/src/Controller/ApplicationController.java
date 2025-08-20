package Controller;

import Util.Scanner_Singleton;
import View.ApplicationView;

import java.sql.SQLException;
import java.util.Scanner;

public class ApplicationController {
    private final Scanner inputScanner = Scanner_Singleton.getInstance().getScanner();
    private final ApplicationView appView = new ApplicationView();

    public void run() throws SQLException {
        boolean running = true;

        while (running) {
            appView.showMainMenu();

            try {
                int inputUser = Integer.parseInt(inputScanner.nextLine());

                switch (inputUser) {
                    case 1:
                        CompanyController.startCompanySelection(inputScanner);
                        break;

                    case 2:
                        appView.showExitMessage();
                        inputScanner.close();
                        System.exit(0);
                        break;

                    default:
                        appView.showInvalidOption();
                        break;
                }

            } catch (NumberFormatException e) {
                appView.showInvalidInputFormat();
            }
        }
    }
}
