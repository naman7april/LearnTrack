package service;
import entity.Student;
import util.IdGenerator;
import java.util.*;
import exception.*;

public class StudentService {
    //list of students
    private final ArrayList<Student> students;
    //constructor
    public StudentService() {
        this.students = new ArrayList<>();
    }

    private void validateName(String firstName, String lastName) {
        if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank()) {
            throw new InvalidInputException("First name and last name cannot be empty.");
        }
    }
    //add a student (overloading methods)
    public void addStudent(String firstName, String lastName, String email, String batch){
        validateName(firstName, lastName);
        students.add (new Student(IdGenerator.getNextStudentId(), firstName, lastName, email, batch));
    }
    public void addStudent(String firstName, String lastName, String batch){
        validateName(firstName, lastName);
        students.add(new Student(IdGenerator.getNextStudentId(), firstName, lastName, batch));
    }

    //view all students
    public ArrayList<Student>  viewStudents(){
        return students;
    }


    //search a student by id
    public Student searchById(int id) throws EntityNotFoundException {
        for(Student student: students){
            if(student.getId() == id) {
                return student;
            }
        }

        throw new EntityNotFoundException("Student with id " + id + " not found");
    }

    //deactivate a student by id
    public void deActivateStudent(int id) throws EntityNotFoundException {
        searchById(id).deactivate();

    }

    public boolean isActive(int id){
        for(Student s : students){
            if(s.getId()==id) return s.isActive();
        }
        return false;
    }



}
