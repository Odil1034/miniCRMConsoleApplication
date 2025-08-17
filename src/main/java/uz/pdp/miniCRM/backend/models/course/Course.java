package uz.pdp.miniCRM.backend.models.course;

import lombok.*;
import lombok.experimental.SuperBuilder;
import uz.pdp.miniCRM.backend.models.BaseModel;

import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@ToString
public class Course extends BaseModel {

    private String title;
    private UUID teacherId;
    private int capacity;
    private boolean isActive;

    public Course(String title, UUID teacherId, int capacity) {
        this.title = title;
        this.teacherId = teacherId;
        this.capacity = capacity;
    }

}
