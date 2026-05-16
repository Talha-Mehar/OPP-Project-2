public class Test{

    public static void main(String[] args) {

        Teacher t1 = new Teacher("T001", "Mr. Khan", "Math");
        Teacher t2 = new Teacher("T002", "Ms. Ahmed", "Science");

        Student s1 = new Student("S001", "Ali", 10);
        Student s2 = new Student("S002", "Sara", 8);

        System.out.println("****Initial State (No Task)****");

        System.out.println(t1.getProfileInfo());
        System.out.println("Role: " + t1.getRole());
        System.out.println("Busy: " + t1.isBusy());

        System.out.println(t2.getProfileInfo());
        System.out.println("Role: " + t2.getRole());
        System.out.println("Busy: " + t2.isBusy());

        System.out.println(s1.getProfileInfo());
        System.out.println("Role: " + s1.getRole());
        System.out.println("Busy: " + s1.isBusy());

        System.out.println(s2.getProfileInfo());
        System.out.println("Role: " + s2.getRole());
        System.out.println("Busy: " + s2.isBusy());

        System.out.println("****State with Valid Tasks ****");

        System.out.println(t1.getProfileInfo());
        System.out.println("Role: " + t1.getRole());
        t1.assignTask();
        System.out.println("Busy: " + t1.isBusy());

        System.out.println(t2.getProfileInfo());
        System.out.println("Role: " + t2.getRole());
        t2.assignTask();
        System.out.println("Busy: " + t2.isBusy());

        System.out.println(s1.getProfileInfo());
        System.out.println("Role: " + s1.getRole());
        s1.assignTask();
        System.out.println("Busy: " + s1.isBusy());

        System.out.println(s2.getProfileInfo());
        System.out.println("Role: " + s2.getRole());
        s2.assignTask();
        System.out.println("Busy: " + s2.isBusy());
        System.out.println("Total Staff Count: " + SchoolStaff.getTotalStaffCount());
    }
}
