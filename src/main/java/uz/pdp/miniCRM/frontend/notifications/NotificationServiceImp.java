package uz.pdp.miniCRM.frontend.notifications;

import java.util.List;
import java.util.Objects;

public class NotificationServiceImp implements NotificationService {
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_RESET = "\u001B[0m";

    @Override
    public void check(List<?> list) {
        if (Objects.isNull(list) || list.isEmpty()) {
            System.out.println(ANSI_RED + "Database is empty" + ANSI_RESET);
        } else {
            System.out.println(ANSI_GREEN + "-------------------DATA----------------" + ANSI_RESET);
        }
    }

    @Override
    public void notificationMessage(String objName, String action, boolean isWorked) {
        String message = isWorked ? "successfully" : "failed";
        String colorCode = isWorked ? ANSI_GREEN : ANSI_RED;
        System.out.println(colorCode + objName + " " + message + " " + action + ANSI_RESET);
    }
}
