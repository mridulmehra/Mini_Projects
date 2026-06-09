package Try;

import java.util.ArrayList;
import java.util.List;

public class Employee {
    int id;
    String name;
    List<Project> prj= new ArrayList<>();

    public Employee(int id, String name, List<Project> prj) {
        this.id = id;
        this.name = name;
        this.prj = prj;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", prj=" + prj +
                '}';
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Project> getPrj() {
        return prj;
    }
}
