package uz.pdp.miniCRM.backend.models;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@SuperBuilder
@Getter
public abstract class BaseModel {

    private UUID id;
    private LocalDateTime createdDate;
    @Setter
    private boolean isDeleted;

    public BaseModel() {
        this.createdDate = LocalDateTime.now();
        this.isDeleted = false;
    }

}
