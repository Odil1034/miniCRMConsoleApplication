package uz.pdp.miniCRM.backend.validation;

import uz.pdp.miniCRM.backend.dto.RegistrationDTO;
import uz.pdp.miniCRM.backend.enums.Gender;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class UserValidator extends AbstractValidator<RegistrationDTO> {

    @Override
    protected void check(RegistrationDTO dto) {
        if (!isValidFirstName(dto.firstName()))
            throw new IllegalArgumentException("Invalid first name");

        if (!isValidLastName(dto.lastName()))
            throw new IllegalArgumentException("Invalid last name");

        if (!isValidUsername(dto.username()))
            throw new IllegalArgumentException("Invalid username");

        if (!isValidEmail(dto.email()))
            throw new IllegalArgumentException("Invalid email");

        if (!isValidPhone(dto.phoneNumber()))
            throw new IllegalArgumentException("Invalid phone number");

        if (!isValidPassword(dto.password()))
            throw new IllegalArgumentException("Invalid password");

        if (!isValidBirthDay(dto.birthDay()))
            throw new IllegalArgumentException("Invalid birth date");
    }
    public static boolean isValidFirstName(String firstname) {
        return firstname != null && !firstname.trim().isEmpty();
    }

    public static boolean isValidLastName(String lastname) {
        return lastname != null && !lastname.trim().isEmpty() && lastname.length() >= 3;
    }

    public static boolean isValidUsername(String username) {
        return username != null && !username.trim().isEmpty() && username.length() >= 3;
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("^\\+?[0-9]{9,15}$");
    }

    public static boolean isValidBirthDay(String birthday) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate parsedDate = LocalDate.parse(birthday, formatter);

            // tug‘ilgan sana kelajakda bo‘lmasligi kerak
            return !parsedDate.isAfter(LocalDate.now());
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }
}
