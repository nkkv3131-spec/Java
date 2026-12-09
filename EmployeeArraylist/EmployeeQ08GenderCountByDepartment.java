import java.util.*;
import java.util.stream.Collectors;

public class EmployeeQ08GenderCountByDepartment {
    public static void main(String[] args) {
        Map<String, Map<String, Long>> result = EmployeeData.createEmployees().stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new,
                        Collectors.groupingBy(e -> e.getGender().toLowerCase(),
                                TreeMap::new, Collectors.counting())));

        result.forEach((department, genderCounts) -> {
            long males = genderCounts.getOrDefault("male", 0L);
            long females = genderCounts.getOrDefault("female", 0L);
            System.out.println(department + " -> Males: " + males + ", Females: " + females);
        });
    }
}
