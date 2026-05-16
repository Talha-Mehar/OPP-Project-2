public class Student implements TaskAssignable {

    private String studentId;
    private String name;
    private int grade;
    private String currentTask;

    public Student(String studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
        this.currentTask = "No task assigned";
    }
    public String getRole() {
        return "Student";
    }
    public void assignTask() {
        if (grade == 10) {
            currentTask = "Complete Algebra Homework";
            System.out.println("Student " + name + " in grade 10 assigned to Complete Algebra Homework.");
        } else {
            currentTask = "Read Chapter Book";
            System.out.println("Student " + name + " in grade 8 assigned to Read Chapter Book.");
        }
    }
    public boolean isBusy() {
        return !currentTask.equals("No task assigned");
    }
    public String getProfileInfo() {
        return "Staff ID: " + studentId +
               ", Name: " + name +
               ", Duty: " + currentTask;
    }
}
