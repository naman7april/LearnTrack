package service;

import entity.*;
import util.IdGenerator;
import java.util.ArrayList;
import exception.*;

public class EnrollmentService {

    private final ArrayList<Enrollment> enrollments;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.enrollments = new ArrayList<>();
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public void enrollStudent(int studentId, int courseId) throws EntityNotFoundException, InvalidOperationException {
        Student student = studentService.searchById(studentId);   // throws if missing
        Course course = courseService.findCourseById(courseId);


        if(!studentService.isActive(studentId)){
            throw new InvalidOperationException("Student is not active");
        }
        if(!courseService.isActive(courseId)){
            throw new InvalidOperationException("Course is not active");
        }
        enrollments.add(new Enrollment(IdGenerator.getNextEnrollmentId(), studentId, courseId, Status.ACTIVE));

    }

    private Enrollment findEnrollment(int id) throws EntityNotFoundException{
        for(Enrollment e: enrollments){
            if(e.getId()==id){
                return e;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + id + " not found.");
    }


    public void completeStatus(int id) throws EntityNotFoundException {
        findEnrollment(id).setStatus(Status.COMPLETED);
    }

    public void cancelStatus(int id) throws EntityNotFoundException {
        findEnrollment(id).setStatus(Status.CANCELLED);
    }

    //listEnrollmentsByStudent(studentId)

    public ArrayList<Enrollment> listEnrollmentsByStudent(int studId){
        ArrayList<Enrollment> temp = new ArrayList<>();
        for(Enrollment e: enrollments){
            if(e.getStudentId()== studId){
                temp.add(e);
            }
        }
        return temp;
    }

}