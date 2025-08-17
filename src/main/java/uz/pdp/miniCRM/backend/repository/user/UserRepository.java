package uz.pdp.miniCRM.backend.repository.user;

import uz.pdp.miniCRM.backend.dto.LoginDTO;
import uz.pdp.miniCRM.backend.dto.RegistrationDTO;
import uz.pdp.miniCRM.backend.models.user.User;
import uz.pdp.miniCRM.backend.repository.BaseRepository;

public interface UserRepository extends BaseRepository<User> {

    User login(LoginDTO loginDTO);
    boolean signup(RegistrationDTO registrationDTO);

    boolean checkUnique(String strField);
}
