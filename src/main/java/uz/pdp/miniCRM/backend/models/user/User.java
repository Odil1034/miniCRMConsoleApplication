package uz.pdp.miniCRM.backend.models.user;

import lombok.*;
import uz.pdp.miniCRM.backend.enums.Gender;
import uz.pdp.miniCRM.backend.models.BaseModel;

import java.time.LocalDate;
import java.util.UUID;

@Builder
@Getter
@Setter
@ToString
public class User extends BaseModel {

    private String fullName;
    private LocalDate birthDay;

    private String username;
    private String password;
    private String email;
    private Gender gender;
    private String phoneNumber;
    private UUID role_id;
    private boolean isActive;
    private boolean isEmailVerified;
    private boolean isPhoneVerified;

    @Builder
    public User(String fullName, String username, String password, UUID roleId) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        role_id = roleId;
        this.gender = Gender.UNKNOWN;
        this.birthDay = null;
        this.email = null;
        this.isActive = true;
        this.isEmailVerified = false;
        this.isPhoneVerified = false;
        this.phoneNumber = null;
    }

}
