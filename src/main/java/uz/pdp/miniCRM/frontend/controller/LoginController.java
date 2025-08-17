package uz.pdp.miniCRM.frontend.controller;

import uz.pdp.miniCRM.backend.dto.LoginDTO;
import uz.pdp.miniCRM.backend.dto.RegistrationDTO;
import uz.pdp.miniCRM.backend.models.user.User;
import uz.pdp.miniCRM.backend.service.user.UserService;
import uz.pdp.miniCRM.backend.service.user.UserServiceImp;
import uz.pdp.miniCRM.backend.validation.UserValidator;
import uz.pdp.miniCRM.frontend.util.MenuUtils;
import uz.pdp.miniCRM.frontend.util.ScanUtils;

import java.security.InvalidParameterException;

import static uz.pdp.miniCRM.frontend.controller.UserController.currentUser;
import static uz.pdp.miniCRM.frontend.controller.UserController.startApp;
import static uz.pdp.miniCRM.frontend.util.ScanUtils.getValidInput;

public class LoginController {
    private static final UserService userService = UserServiceImp.getInstance();

    public static boolean Registration() {
        boolean isRegistrated = false;
        while (true) {
            if (currentUser == null) {
                MenuUtils.menu(MenuUtils.REGISTRATION);
                Integer choosesMenu = ScanUtils.enterNum("Choose: ");
                switch (choosesMenu) {
                    case 1 -> isRegistrated = login();
                    case 2 -> {
                        isRegistrated = signup();
                        if (isRegistrated) {
                            login();
                        } else {
                            System.out.println("WRONG DOING");
                        }
                    }
                    case 3 -> exit();
                    default -> throw new InvalidParameterException("You entered an incorrect number");
                }
                return isRegistrated;

            } else {
                if (!currentUser.isDeleted()) {
                    if (currentUser.isActive()) {
                        isRegistrated = true;
                        return isRegistrated;
                    } else {
                        break;
                    }
                } else {
                    System.out.println("This user has been deleted");
                    logout();
                }
            }
        }
        return isRegistrated;
    }

    private static void exit() {
        currentUser = null;
    }

    private static void logout() {
        currentUser = null;
        startApp();
    }

    public static boolean login() {
        MenuUtils.repeatStr("LOGIN");

        String username = ScanUtils.enterStr("Enter username: ");
        String password = ScanUtils.enterStr("Enter password: ");
        String email = ScanUtils.enterStr("Enter email: ");
        LoginDTO loginDTO = LoginDTO.builder()
                .username(username)
                .password(password)
                .email(email)
                .build();
        User curUser = userService.login(loginDTO);
        if (curUser != null) {
            currentUser = curUser;
            return true;
        } else {
            return false;
        }
    }

    public static boolean signup() {
        MenuUtils.repeatStr("SIGN UP");

        String username = getValidInput("Enter username: ", UserValidator::isValidUsername);
        String password = getValidInput("Enter password: ", UserValidator::isValidPassword);
        String email = getValidInput("Enter email: ", UserValidator::isValidEmail);

        RegistrationDTO dto = RegistrationDTO.builder()
                .username(username)
                .password(password)
                .email(email)
                .build();

        return userService.signup(dto);
    }

}
