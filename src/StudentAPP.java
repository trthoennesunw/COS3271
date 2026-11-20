public class StudentAPP extends Person{

    private String major, classRank, email;

    public StudentAPP(String firstName, String lastName, int age, String major, String classRank, String email) {
        super(firstName,lastName,age);
        this.major = major;
        this.classRank = classRank;
        this.email = email;
    }

    public String getClassRank() {
        return classRank;
    }

    public String getMajor() {
        return major;
    }
    @Override
    public String getOccupation() {
        return "student";
    }
    public String getEmail() {
        return email;
    }

    public void setClassRank(String classRank) {
        this.classRank = classRank;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMajor(String major) {
        this.major = major;
    }
    public void goToClass(String className) {
        System.out.println(getFirstName() + " " + getLastName() + " Is going to " + className);
    }


}
