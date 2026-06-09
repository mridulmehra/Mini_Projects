package Try;

public class Project {
    String projectName;
    int hoursWorked;

    public String getProjectName() {
        return projectName;
    }

    @Override
    public String toString() {
        return "Project{" +
                "projectName='" + projectName + '\'' +
                ", hoursWorked=" + hoursWorked +
                '}';
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public Project(String projectName, int hoursWorked) {
        this.projectName = projectName;
        this.hoursWorked = hoursWorked;
    }
}
