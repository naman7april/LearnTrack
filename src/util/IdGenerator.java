package util;

public class IdGenerator {
    private static int studentId=0;
    public static int getNextStudentId() {
        studentId++;
        return studentId;
    }
    private static int courseId=0;
    public static int getNextCourseId() {
        courseId++;
        return courseId;
    }

    private static int enrollmentId=0;
    public static int getNextEnrollmentId() {
        enrollmentId++;
        return enrollmentId;
    }
}
