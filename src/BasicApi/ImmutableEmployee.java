package BasicApi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class ImmutableEmployee {
    private final int id;
    private final String name;
    private final List<String> departments;

    public ImmutableEmployee(int id, String name, List<String> departments) {
        this.id = id;
        this.name = name;
        // Defensive copy to prevent external modifications
        this.departments = Collections.unmodifiableList(List.copyOf(departments));
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Return an unmodifiable view to prevent modification
    public List<String> getDepartments() {
        return departments;
    }

    public static void main(String[] args) {
        ImmutableEmployee emp = new ImmutableEmployee(1, "Alice", Arrays.asList("HR", "Finance"));

        System.out.println(emp.getName());         // Alice
        System.out.println(emp.getDepartments());  // [HR, Finance]

        // Trying to modify the departments list will throw UnsupportedOperationException
        emp.getDepartments().add("IT"); // Error!
    }
}