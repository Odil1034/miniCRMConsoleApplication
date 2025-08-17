package uz.pdp.miniCRM.backend.exception;

public class ExceptionManager {

    public static void handle(Exception e) {
        System.out.println("[ERROR]= " + e.getMessage());
    }
}
