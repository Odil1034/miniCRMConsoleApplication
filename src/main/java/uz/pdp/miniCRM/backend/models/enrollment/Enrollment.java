package uz.pdp.miniCRM.backend.models.enrollment;

import lombok.Getter;
import lombok.Setter;
import uz.pdp.miniCRM.backend.enums.EnrollmentStatus;
import uz.pdp.miniCRM.backend.models.BaseModel;

import java.util.UUID;

@Getter
@Setter
public class Enrollment extends BaseModel {

    private UUID studentId;
    private UUID courseId;
    private EnrollmentStatus status = EnrollmentStatus.ACTIVE;

    public Enrollment(UUID studentId, UUID courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

}
