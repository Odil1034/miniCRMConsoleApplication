package uz.pdp.miniCRM.backend.service.enrollment;

import uz.pdp.miniCRM.backend.models.course.Course;
import uz.pdp.miniCRM.backend.models.enrollment.Enrollment;
import uz.pdp.miniCRM.backend.models.user.User;

import java.util.List;
import java.util.UUID;

public class EnrollmentServiceImp implements EnrollmentService {


    @Override
    public boolean enroll(String studentId, String courseId) {
        return false;
    }

    @Override
    public boolean complete(String enrollmentId) {
        return false;
    }

    @Override
    public boolean drop(String enrollmentId) {
        return false;
    }

    @Override
    public List<Course> getByStudent(String studentId) {
        return List.of();
    }

    @Override
    public List<User> getByCourse(UUID id) {
        return List.of();
    }

    @Override
    public boolean create(Enrollment enrollment) {
        return false;
    }

    @Override
    public Enrollment findById(UUID id) {
        return null;
    }

    @Override
    public Enrollment update(Enrollment enrollment) {
        return null;
    }

    @Override
    public void delete(Enrollment enrollment) {

    }

    @Override
    public List<Enrollment> getAll() {
        return List.of();
    }
}
