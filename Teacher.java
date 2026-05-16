public class Teacher extends SchoolStaff {

    private String subject;

    public Teacher(String staffId, String name, String subject) {
        super(staffId, name);
        this.subject = subject;
    }

    public String getRole() {
        return "Teacher";
    }

    public void assignTask() {
        if (subject.equalsIgnoreCase("Math")){
            currentTask = "Prepare Math Lesson";
            System.out.println("Teacher " + name + " assigned to Prepare Math Lesson.");
        } else {
            currentTask = "Conduct Science Experiment";
            System.out.println("Teacher " + name + " assigned to Conduct Science Experiment.");
        }
    }

    public boolean isBusy() {
        return !currentTask.equals("No task assigned");
    }
}
