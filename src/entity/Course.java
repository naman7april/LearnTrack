package entity;

public class Course {
    private int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;
    public Course(int id, String courseName, String description, int durationInWeeks) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = true;
    }
    public int getId() {
        return this.id;
    }
    public String getCourseName() {
        return this.courseName;
    }
    public String getDescription() {
        return this.description;
    }
    public int getDurationInWeeks() {
        return this.durationInWeeks;
    }
    public boolean isActive() {
        return this.active;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }
    public void deActivate() {
        this.active = false;
    }
    public void activate() {
        this.active = true;
    }



}
