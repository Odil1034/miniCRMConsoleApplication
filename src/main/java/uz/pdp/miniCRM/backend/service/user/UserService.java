package uz.pdp.miniCRM.backend.service.user;

import uz.pdp.miniCRM.backend.dto.ConfirmationEmailDTO;
import uz.pdp.miniCRM.backend.dto.ConfirmationPhoneNumberDTO;
import uz.pdp.miniCRM.backend.dto.LoginDTO;
import uz.pdp.miniCRM.backend.dto.RegistrationDTO;
import uz.pdp.miniCRM.backend.models.user.User;
import uz.pdp.miniCRM.backend.service.BaseService;

public interface UserService extends BaseService<User> {

    User login(LoginDTO loginDTO);
    boolean signup(RegistrationDTO registrationDTO);
    boolean confirmationPassword(ConfirmationEmailDTO dto);
    boolean confirmationPhoneNumber(ConfirmationPhoneNumberDTO dto);

}
