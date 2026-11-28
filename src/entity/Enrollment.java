package entity;
import java.time.LocalDate;

public class Enrollment {
    private int id;
    private int studentId;
    private int courseId;
    private LocalDate enrollmentDate;
    private Status status;

    public Enrollment(int id, int studentId, int courseId, Status status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.status = status;
        this.enrollmentDate = LocalDate.now();
    }
    public int getId() {
        return this.id;
    }
    public int getStudentId() {
        return this.studentId;
    }
    public int getCourseId() {
        return this.courseId;
    }
    public LocalDate getEnrollmentDate() {
        return this.enrollmentDate;
    }
    public Status getStatus() {
        return this.status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }
}
