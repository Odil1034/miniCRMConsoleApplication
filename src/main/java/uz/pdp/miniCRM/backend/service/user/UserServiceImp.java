package uz.pdp.miniCRM.backend.service.user;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import uz.pdp.miniCRM.backend.dto.ConfirmationEmailDTO;
import uz.pdp.miniCRM.backend.dto.ConfirmationPhoneNumberDTO;
import uz.pdp.miniCRM.backend.dto.LoginDTO;
import uz.pdp.miniCRM.backend.dto.RegistrationDTO;
import uz.pdp.miniCRM.backend.enums.Gender;
import uz.pdp.miniCRM.backend.models.user.User;
import uz.pdp.miniCRM.backend.repository.user.UserRepositoryImp;
import uz.pdp.miniCRM.backend.repository.user.UserRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class UserServiceImp implements UserService {

    private static final Log log = LogFactory.getLog(UserServiceImp.class);
    private static UserService userService;
    private static UserRepository userRepository = UserRepositoryImp.getInstance();

    private UserServiceImp() {
    }

    public static UserService getInstance() {
        if (userService == null) {
            userService = new UserServiceImp();
        }
        return userService;
    }

    @Override
    public User login(LoginDTO loginDTO) {
        boolean isUniqUsername = checkUnique(loginDTO.username());
        boolean isUniqEmail = checkUnique(loginDTO.email());
        if (isUniqUsername && isUniqEmail) {
            userRepository.login(loginDTO);
        }
        return null;
    }

    private boolean checkUnique(String strField) {
        return userRepository.checkUnique(strField);
    }

    @Override
    public boolean signup(RegistrationDTO dto) {
        boolean isUniqUsername = checkUnique(dto.username());
        boolean isUniqEmail = checkUnique(dto.email());

        // checking unique username and password
        if (isUniqUsername) {
            System.out.println("username: " + dto.username() + "already exist");
            return false;
        } else if (isUniqEmail) {
            System.out.println("email: " + dto.email() + "already exist");
            return false;
        } else {
            // creating and sending repository
            LocalDate birthday = LocalDate.parse(dto.birthDay());
            User.builder()
                    .gender(Gender.UNKNOWN)
                    .fullName(dto.firstName() + " " + dto.lastName())
                    .password(dto.password())
                    .email(dto.email())
                    .phoneNumber(dto.phoneNumber())
                    .role_id(UUID.fromString("9d6f4457-f9fc-4a73-b7c9-f7c5824d70ac")) // ROLE_USER
                    .birthDay(birthday)
                    .isActive(true)
                    .isEmailVerified(false)
                    .isPhoneVerified(false)
                    .build();
        }
        return false;
    }

    @Override
    public boolean confirmationPassword(ConfirmationEmailDTO dto) {
        return false;
    }

    @Override
    public boolean confirmationPhoneNumber(ConfirmationPhoneNumberDTO dto) {
        return false;
    }

    @Override
    public boolean create(User user) {
        return false;
    }

    @Override
    public User findById(UUID id) {
        return null;
    }

    @Override
    public User update(User dto) {
        /*boolean isUniqUsername = checkUnique(dto.username());
        boolean isUniqEmail = checkUnique(dto.email());

        // checking unique username and password
        if (isUniqUsername) {
            System.out.println("username: " + dto.username() + "already exist");
            return false;
        } else if (isUniqEmail) {
            System.out.println("email: " + dto.email() + "already exist");
            return false;
        } else {
            // creating and sending repository
            LocalDate birthday = LocalDate.parse(dto.birthDay());
            User.builder()
                    .gender(Gender.UNKNOWN)
                    .fullName(dto.firstName() + " " + dto.lastName())
                    .password(dto.password())
                    .email(dto.email())
                    .phoneNumber(dto.phoneNumber())
                    .role_id(UUID.fromString("9d6f4457-f9fc-4a73-b7c9-f7c5824d70ac")) // ROLE_USER
                    .birthDay(birthday)
                    .isActive(true)
                    .isEmailVerified(false)
                    .isPhoneVerified(false)
                    .build();
        }
        return false;*/
        return null;
    }

    @Override
    public void delete(User user) {

    }

    @Override
    public List<User> getAll() {
        return List.of();
    }
}
