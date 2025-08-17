package uz.pdp.miniCRM.frontend.notifications;

import java.util.List;

public interface NotificationService {

    void check(List<?> list);
    void notificationMessage(String obj, String action, boolean isWorked);

}
