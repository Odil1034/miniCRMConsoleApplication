package uz.pdp.miniCRM.frontend.controller;

import uz.pdp.miniCRM.backend.dto.RegistrationDTO;
import uz.pdp.miniCRM.backend.models.user.User;
import uz.pdp.miniCRM.backend.service.user.UserService;
import uz.pdp.miniCRM.backend.service.user.UserServiceImp;
import uz.pdp.miniCRM.backend.validation.UserValidator;
import uz.pdp.miniCRM.frontend.util.MenuUtils;

import static uz.pdp.miniCRM.frontend.util.ScanUtils.getValidInput;

public class UserController {

    private UserService userService = UserServiceImp.getInstance();

    public static User currentUser = null;

    public static void startApp() {

        if (LoginController.Registration()){
            afterLogin();
        } else{
            startApp();
        }
    }

    private static void afterLogin() {
        while (true) {
            MenuUtils.menu(MenuUtils.USER);
        }
    }

    public static boolean update() {
        MenuUtils.repeatStr("SIGN UP");

        String firstName   = getValidInput("Enter firstName: ", UserValidator::isValidFirstName);
        String lastName    = getValidInput("Enter lastName: ", UserValidator::isValidLastName);
        String username    = getValidInput("Enter username: ", UserValidator::isValidUsername);
        String password    = getValidInput("Enter password: ", UserValidator::isValidPassword);
        String email       = getValidInput("Enter email: ", UserValidator::isValidEmail);
        String phoneNumber = getValidInput("Enter phoneNumber: ", UserValidator::isValidPhone);
        String birthDay    = getValidInput("Enter birthDay (yyyy-MM-dd): ", UserValidator::isValidBirthDay);

        RegistrationDTO dto = RegistrationDTO.builder()
                .username(username)
                .firstName(firstName)
                .lastName(lastName)
                .gender("UNKNOWN")
                .email(email)
                .birthDay(birthDay)
                .phoneNumber(phoneNumber)
                .password(password)
                .build();

        return userService.update(dto);
    }
}
