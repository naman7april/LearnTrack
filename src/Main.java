import entity.*;
import service.CourseService;
import service.EnrollmentService;
import service.StudentService;
import exception.*;

import java.util.*;
class Main{
    public static int readInt(Scanner sc, String prompt){
        while(true){
            System.out.print(prompt);
            try{
                return Integer.parseInt(sc.nextLine().trim());
            }
            catch(NumberFormatException e){
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void manageStudents(Scanner sc, StudentService studentService){
        while(true){
            System.out.println("1.Add student");
            System.out.println("2.View all Students");
            System.out.println("3.Search Student by Id");
            System.out.println("4.Deactivate Student by Id");
            System.out.println("5.Back");
            int choice = readInt(sc, "Enter your choice: ");

            try{
                switch(choice){
                    case 1:
                        System.out.println("Enter first name:");
                        String firstName = sc.nextLine();
                        System.out.println("Enter last name:");
                        String lastName = sc.nextLine();
                        System.out.println("Enter batch name:");
                        String batch = sc.nextLine();
                        System.out.println("Enter email address:");
                        String email = sc.nextLine();
                        studentService.addStudent(firstName, lastName,email,  batch );
                        System.out.println("Student has been added successfully");
                        break;
                    case 2:
                        ArrayList<Student> students = studentService.viewStudents();
                        if(students.isEmpty()){
                            System.out.println("No students found");
                        }
                        for(Student stud: students){
                            System.out.println("Student Details");
                            System.out.println("Student Id: "+ stud.getId());
                            System.out.println("Student Name: "+ stud.getName());
                            System.out.println("Student Email: "+ stud.getEmail());
                            System.out.println("Student Batch Name: "+ stud.getBatch());
                            System.out.println("Is student active: "+ stud.isActive());
                        }
                        break;
                    case 3:

                        int id = readInt(sc, "Enter student Id to search: ");
                        Student stud = studentService.searchById(id);
                        System.out.println("Student Details");
                        System.out.println("Student Id: "+ stud.getId());
                        System.out.println("Student Name: "+ stud.getName());
                        System.out.println("Student Email: "+ stud.getEmail());
                        System.out.println("Student Batch: "+ stud.getBatch());
                        System.out.println("Is student active: "+ stud.isActive());
                        break;
                    case 4:
                        id = readInt(sc, "Enter student Id to deactivate: ");
                        studentService.deActivateStudent(id);
                        System.out.println("Student deactivated.");
                        break;
                    case 5:
                        System.out.println("Back");
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            }
            catch(EntityNotFoundException | InvalidInputException e){
                System.out.println("Error: " + e.getMessage());
            }

        }
    }

    public static void manageCourses(Scanner sc, CourseService courseService){
    //add a course
    //view all courses
    //deactivate course by Id
        while(true){
            System.out.println("1.Add course");
            System.out.println("2.View all courses");
            System.out.println("3.Deactivate course by Id");
            System.out.println("4.Activate course by Id");
            System.out.println("5. Back");
            int choice = readInt(sc, "Enter your choice: ");
            try{
                switch(choice){
                    case 1:
                        System.out.println("Enter course name:");
                        String name = sc.nextLine();
                        System.out.println("Enter course description:");
                        String description = sc.nextLine();
                        int duration = readInt(sc, "Enter duration in week: ");
                        courseService.addCourse(name, description, duration);
                        System.out.println("Course has been added successfully");
                        break;
                    case 2:
                        if(!courseService.viewAllCourses().isEmpty()){
                            ArrayList<Course> courses = courseService.viewAllCourses();
                            for(Course c: courses){
                                System.out.println("Course Details");
                                System.out.println("Course Id: "+ c.getId());
                                System.out.println("Course Name: "+ c.getCourseName());
                                System.out.println("Course Description: "+ c.getDescription());
                                System.out.println("Course duration: "+c.getDurationInWeeks());
                                System.out.println("Is active:" + c.isActive());
                            }
                        }
                        else System.out.println("No courses added yet");
                        break;

                    case 3:
                        int id = readInt(sc, "Enter course ID to deactivate: ");

                        courseService.deActivateCourse(id);
                        break;
                    case 4:
                        id = readInt(sc, "Enter course ID to deactivate: ");

                        courseService.activateCourse(id);
                        break;
                    case 5:
                        return;

                    default:
                        System.out.println("Invalid choice");

                }
            }
            catch(EntityNotFoundException | InvalidInputException e){
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static void manageEnrollment(Scanner sc, EnrollmentService enrollmentService) {
        while (true) {
            System.out.println("===== ENROLLMENT MANAGEMENT =====");
            System.out.println("1. Enroll student");
            System.out.println("2. View enrollments by student ID");
            System.out.println("3. Complete enrollment");
            System.out.println("4. Cancel enrollment");
            System.out.println("5. Back");

            int choice = readInt(sc, "Enter your choice: ");

            try{
                switch (choice) {
                    case 1:
                        int studentId = readInt(sc, "Enter student ID: ");

                        int courseId = readInt(sc, "Enter course ID: ");

                        enrollmentService.enrollStudent(studentId, courseId);
                        break;

                    case 2:
                        studentId = readInt(sc, "Enter student ID: ");

                        ArrayList<Enrollment> enrollments =
                                enrollmentService.listEnrollmentsByStudent(studentId);

                        if (enrollments.isEmpty()) {
                            System.out.println("No enrollments found for this student");
                        } else {
                            for (Enrollment e : enrollments) {
                                System.out.println("Enrollment ID: " + e.getId());
                                System.out.println("Student ID: " + e.getStudentId());
                                System.out.println("Course ID: " + e.getCourseId());
                                System.out.println("Enrollment Date: " + e.getEnrollmentDate());
                                System.out.println("Status: " + e.getStatus());
                                System.out.println("------------------------");
                            }
                        }
                        break;

                    case 3:
                        int enrollmentId = readInt(sc, "Enter enrollment ID to complete: ");

                        enrollmentService.completeStatus(enrollmentId);
                        break;

                    case 4:
                        enrollmentId = readInt(sc, "Enter enrollment ID to cancel: ");

                        enrollmentService.cancelStatus(enrollmentId);
                        break;

                    case 5:
                        return;

                    default:
                        System.out.println("Invalid choice");
                }
            }
            catch(EntityNotFoundException | InvalidOperationException e){
                System.out.println("Error: " + e.getMessage());
            }

        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        CourseService courseService = new CourseService();
        StudentService studentService = new StudentService();
        EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

        while(true){
            System.out.println("1.Manage Students");
            System.out.println("2.Manage Courses");
            System.out.println("3.Manage Enrollments");
            System.out.println("4.Exit");
            int choice = readInt(sc, "Enter your choice: ");

            switch(choice){
                case 1:
                    manageStudents(sc, studentService);
                    break;
                case 2:
                    manageCourses(sc, courseService);
                    break;
                case 3:
                    manageEnrollment(sc, enrollmentService);
                    break;
                case 4:
                    System.out.println("Exiting LearnTrack....");
                    return;
                default:
                    System.out.println("Wrong choice");
            }
        }
    }
}