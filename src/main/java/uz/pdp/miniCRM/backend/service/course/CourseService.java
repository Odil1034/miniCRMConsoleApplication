package uz.pdp.miniCRM.backend.service.course;

import uz.pdp.miniCRM.backend.models.course.Course;
import uz.pdp.miniCRM.backend.service.BaseService;

public interface CourseService extends BaseService<Course> {

    boolean create(String title, String teacherName, int capacity);

}
