package uz.pdp.miniCRM.frontend.util;

public interface MenuUtils {

    int COUNT_OF_REPEAT = 20;

    String REGISTRATION = """
            [1] -> LOGIN
            [2] -> SIGN_UP
            
            [0] -> EXIT
            """;

    String USER = """
            [1] -> REGISTRATION
            [2] -> LOGIN
            [3] -> SHOW ALL COURSES
            
            [0] -> EXIT
            """;
    String STUDENT = """
            [1] -> MY_COURSES
            [2] -> CONFIRMATION (email or phoneNumber)
            [3] -> EDIT PROFILE
            
            [9] -> LOG OUT
            [0] -> EXIT
            """; // [4] -> contact admin

    String TEACHER = """
            [1] -> MY COURSES
            [2] -> ALL COURSES
            [3] -> EDIT PROFILE
            [4] -> CONFIRMATION (email or phoneNumber)
            
            [9] -> LOG OUT
            [0] -> EXIT
            """;

    String ADMIN = """
            [1] -> MANAGE COURSES
            [2] -> MANAGE USERS
            [3] -> MANAGE TEACHERS
            [4] -> EDIT PROFILE
            [5] -> CONFIRMATION (email or phoneNumber)
            
            [9] -> LOG OUT
            [0] -> EXIT
            """;

    String SUPER_ADMIN = """
            [1] -> MANAGE COURSES
            [2] -> MANAGE USERS
            [3] -> MANAGE TEACHERS
            [4] -> MANAGE ADMINS
            [5] -> EDIT PROFILE
            
            [9] -> LOG OUT
            [0] -> EXIT
            """;

    static void menu(String registration) {
        System.out.println(registration);
    }

    static void repeatStr(String login) {
        System.out.println("=".repeat(COUNT_OF_REPEAT) + "\n" + login + "\n" + "=".repeat(COUNT_OF_REPEAT));
    }

    static void repeatStr(int countOfRepeat, String login) {
        System.out.println("=".repeat(countOfRepeat) + "\n" + login + "\n" + "=".repeat(countOfRepeat));
    }
}
