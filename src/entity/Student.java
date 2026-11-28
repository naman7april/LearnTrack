package entity;

public class Student extends Person {
    private String batch;
    private boolean active;
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, null);
        this.batch = batch;
        this.active = true;
    }

    public String getName(){
        return getFirstName()+" "+getLastName();
    }
    public String getBatch() {
        return batch;
    }
    public void deactivate() {
        this.active = false;
    }
    public void activate(){this.active = true;}
    public boolean isActive() {
        return active;
    }


}
