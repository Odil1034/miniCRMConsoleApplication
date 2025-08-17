package uz.pdp.miniCRM.backend.models.confirmation;

import lombok.*;
import lombok.experimental.SuperBuilder;
import uz.pdp.miniCRM.backend.enums.MailType;
import uz.pdp.miniCRM.backend.models.BaseModel;

import java.util.UUID;

@Getter
@SuperBuilder
@ToString
public class ConfirmationEmail extends BaseModel {

    private UUID userId;
    private String message;
    @Setter
    private Integer code;
    @Setter
    private MailType mailType;

}
