package com.edupath.repository;
import com.edupath.model.Course;
import java.util.ArrayList;
import java.util.List;
public class CourseRepository{
    private static final List<Course> courses=new ArrayList<>();
    private static Long currentId=1L;
    static {
        courses.add(new Course(currentId++,"Java Core","Nguyen Van A",40,null));
        courses.add(new Course(currentId++,"Spring MVC","Tran Van B",60,null));
    }

    public static List<Course> findAll(){
        return courses;
    }
    public static void add(Course c){
        c.setId(currentId++);
        courses.add(c);
    }
    public static Course findById(Long id){
        for(Course c:courses){
            if (c.getId().equals(id)){
                return c;
            }
        }
        return null;
    }
    public static void update(Course course){
        for (int i = 0; i < courses.size(); i++){
            if (courses.get(i)
                    .getId()
                    .equals(course.getId())){
                courses.set(i, course);
                break;
            }
        }
    }
    public static void delete(Long id){
        courses.removeIf(
                c -> c.getId().equals(id)
        );
    }
    public static List<Course> search(String keyword){
        if (keyword==null||keyword.trim().isEmpty()){
            return courses;
        }
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCourseName().toLowerCase().contains(keyword.toLowerCase())||c.getInstructor().toLowerCase().contains(keyword.toLowerCase())){
                result.add(c);
            }
        }
        return result;
    }
}