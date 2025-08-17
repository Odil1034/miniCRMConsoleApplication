package uz.pdp.miniCRM.backend.models.confirmation;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.miniCRM.backend.models.BaseModel;

import java.util.UUID;

@Getter
@Setter
@Builder
public class ConfirmationPhoneNumber extends BaseModel {

    private UUID user_id;
    private Integer code;
    private String message;

}
