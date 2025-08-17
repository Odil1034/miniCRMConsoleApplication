package uz.pdp.miniCRM.backend.models.admin;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import uz.pdp.miniCRM.backend.models.BaseModel;

@Getter
@Setter
@Builder
@ToString
public class Admin extends BaseModel {

    private DepartmentType department;
    private AccessLevel accessLevel;

    private enum DepartmentType {
        IT,
        EDUCATION,
        FINANCE,
        MANAGEMENT
    }

    private enum AccessLevel {
        SUPER_ADMIN,
        MODERATOR,
    }
}
