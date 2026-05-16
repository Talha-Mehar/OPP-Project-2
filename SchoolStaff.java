public abstract class SchoolStaff implements TaskAssignable {

    public String staffId;
    public String name;
    public String currentTask;

    private static int totalStaffCount = 0;

    public SchoolStaff(String staffId, String name) {
        this.staffId = staffId;
        this.name = name;
        this.currentTask = "No task assigned";
        totalStaffCount++;
    }
    public String getProfileInfo() {
        return "Staff ID: " + staffId +
               ", Name: " + name +
               ", Duty: " + currentTask;
    }

    public static int getTotalStaffCount() {
        return totalStaffCount;
    }

    public abstract String getRole();
}
