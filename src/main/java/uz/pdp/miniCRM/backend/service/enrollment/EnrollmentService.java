package uz.pdp.miniCRM.backend.service.enrollment;

import uz.pdp.miniCRM.backend.models.enrollment.Enrollment;
import uz.pdp.miniCRM.backend.models.course.Course;
import uz.pdp.miniCRM.backend.models.user.User;
import uz.pdp.miniCRM.backend.service.BaseService;

import java.util.List;
import java.util.UUID;

public interface EnrollmentService extends BaseService<Enrollment> {

    boolean enroll(String studentId, String courseId);

    boolean complete(String enrollmentId);

    boolean drop(String enrollmentId);

    List<Course> getByStudent(String studentId);

    List<User> getByCourse(UUID id);

}
