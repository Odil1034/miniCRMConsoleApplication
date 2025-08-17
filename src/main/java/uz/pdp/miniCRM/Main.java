package uz.pdp.miniCRM;

import uz.pdp.miniCRM.backend.exception.ExceptionManager;
import uz.pdp.miniCRM.frontend.controller.UserController;

public class Main {

    public static void main(String[] args) {
        try {
            UserController.startApp();
        } catch (Exception e) {
            ExceptionManager.handle(e);
        }
    }
}
