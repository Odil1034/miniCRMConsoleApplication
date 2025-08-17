package uz.pdp.miniCRM.backend.models.rolepermission;

import lombok.Builder;
import lombok.Getter;
import uz.pdp.miniCRM.backend.models.BaseModel;

import java.util.UUID;

@Getter
@Builder
public class RolePermission extends BaseModel {

    private UUID role_id;
    private UUID permission_id;

}
