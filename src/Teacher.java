public class Teacher extends Person{
    private String subject;
    private int yearsOfExperience;

    public Teacher(String firstName, String lastName, int age, String subject, int yearsOfExperience) {
        super(firstName, lastName, age);
        this.subject = subject;
        this.yearsOfExperience = yearsOfExperience;

    }

    @Override
    public double getHeight() {
        return super.getHeight();
    }

    public String getSubject() {
        return subject;
    }
    @Override
    public String getOccupation() {
        return "teacher";
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

}
