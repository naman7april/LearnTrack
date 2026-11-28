package service;
import entity.*;
import java.util.*;
import util.*;
import exception.*;

public class CourseService {
    private final ArrayList<Course> courses;
    public CourseService(){
        this.courses = new ArrayList<>();
    }
    public void addCourse(String name, String description, int durationInWeeks) {
        if (name == null || name.isBlank()) {
            throw new InvalidInputException("Course name cannot be empty.");
        }
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration must be at least 1 week.");
        }
        courses.add(new Course(IdGenerator.getNextCourseId(), name, description, durationInWeeks));
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        for (Course c : courses) {
            if (c.getId() == id) return c;
        }
        throw new EntityNotFoundException("Course with ID " + id + " not found.");
    }

    public ArrayList<Course> viewAllCourses(){
        return courses;
    }

    public void deActivateCourse(int id) throws EntityNotFoundException {
        findCourseById(id).deActivate();
    }

    public void activateCourse(int id) throws EntityNotFoundException {
        findCourseById(id).activate();

    }

    public boolean isActive(int id){
        for(Course c: courses){
            if(c.getId()==id) return c.isActive();
        }
        return false;
    }

    public boolean isPresent(int id){
       for(Course c: courses){
           if(c.getId()==id){
               return true;
           }
       }
       return false;

    }

}
