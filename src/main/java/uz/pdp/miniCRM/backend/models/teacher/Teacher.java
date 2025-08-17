package uz.pdp.miniCRM.backend.models.teacher;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.miniCRM.backend.models.BaseModel;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@SuperBuilder
@AllArgsConstructor
public class Teacher extends BaseModel {

    private UUID userId;
    @Setter
    private String specialization;      // Mathematics, Computer_science, English
    @Setter
    private TeacherDegree degree;
    @Setter
    private LocalDate experienceYear;   // 1 year

    private enum TeacherDegree {
        BACHELOR,
        MASTER,
        PhD
    }

    private enum TeacherSpecialization {
        JAVA,
        PYTHON,
        C,
        GO,
        GOLANG,
        JAVA_SCRIPT,
        HTML,
        CSS,
        MOBILE
    }

}
