package View;

import Constants.Message;
import Modal.Company;
import Util.PrintUtil;
import java.util.*;

public class CompanyView {

    public static void printNoCompanyFound() {
        PrintUtil.printMessage(Message.NO_EXISTING_COMPANY_FOUND);
    }

    public static Map<Integer, Company> displayCompanies(List<Company> companies) {
        Map<Integer, Company> map = new HashMap<>();
        PrintUtil.printMessage(Message.EXISTING_COMAPNY);

        for (int i = 0; i < companies.size(); i++) {
            map.put(i + 1, companies.get(i));
            System.out.printf("║  %d. %-32s ║\n", (i + 1), companies.get(i).getCompany_Name());
        }

        PrintUtil.printMessage(Message.EXISTING_COMPANY_SEPRATION);
        return map;
    }

    public static void promptSelectOption() {
        System.out.print(Message.SELECT_OPTION);
    }

    public static void printExitMessage() {
        PrintUtil.printMessage(Message.EXIT_MESSAGE);
    }

    public static void printInvalidInput() {
        PrintUtil.printMessage(Message.INVALID_INPUT);
    }

    public static void printRoleSelection() {
        PrintUtil.printMessage(Message.ROLE_SELECT);
    }

    public static void printInvalidRoleSelection() {
        PrintUtil.printMessage(Message.INVALID_ROLE_SELECTION);
    }
}
