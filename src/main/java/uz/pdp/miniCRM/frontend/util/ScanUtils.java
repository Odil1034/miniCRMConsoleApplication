package uz.pdp.miniCRM.frontend.util;

import java.util.Scanner;
import java.util.function.Function;

/**
 * @author Baxriddinov Odiljon
 */
public interface ScanUtils {

    Scanner scanNum = new Scanner(System.in);
    Scanner scanStr = new Scanner(System.in);

    static String enterStr(String message) {
        System.out.print(message);
        return scanStr.nextLine();
    }

    static Integer enterNum(String message) {
        System.out.print(message);
        return scanNum.nextInt();
    }

    static String getValidInput(String message, Function<String, Boolean> validator) {
        while (true) {
            String input = ScanUtils.enterStr(message);
            if (validator.apply(input)) {
                return input;
            }
            System.out.println("❌ Invalid input, please try again!");
        }
    }




}
