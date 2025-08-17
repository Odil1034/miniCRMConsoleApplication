package uz.pdp.miniCRM.backend.models.student;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.pdp.miniCRM.backend.models.BaseModel;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@SuperBuilder
public class Student extends BaseModel {

    private UUID user_id;
    @Setter
    private Integer grade;      // 1-kurs, 2-kurs
    @Setter
    private UUID course_id;
    @Setter
    private LocalDate enrollmentYear;   // 2025-08-17 yyyy-MM-dd
    @Setter
    private Double GPA;

}
