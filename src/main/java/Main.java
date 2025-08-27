import java.time.LocalDate;
import java.time.Period;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class Main {
    //Source material
     static List<Employee> listOfEmployees = generateListOfEmployees();
    public static void main(String[] args) {




//          System.out.println("Average salary by department:");
//          calculateAverageSalaryByDepartment().forEach((department, avgSalary) ->
//          System.out.println(department + ": " + avgSalary));
    }

    public static List<Employee> generateListOfEmployees(){

        Employee employee1 = new Employee("Hanne", java.time.LocalDate.of(1989, 11, 28), "IT", 1000);
        Employee employee2 = new Employee("Kristine", java.time.LocalDate.of(2001, 2, 24), "IT", 2000);
        Employee employee3 = new Employee("Gitte", java.time.LocalDate.of(1995, 3, 13), "HR", 31000);
        Employee employee4 = new Employee("Kristian", java.time.LocalDate.of(1949, 7, 18), "Shortcut specialist ", 1);
        Employee employee5 = new Employee("Johan", java.time.LocalDate.of(1980, 6, 13), "AI Engineer", 200);
        return List.of(employee1, employee2, employee3, employee4, employee5);
    }

    public static List<Employee> eldestEmployees(){
        //Task 2.
        List<Employee> AgeList = listOfEmployees.stream().sorted(Comparator.comparing(Employee :: getBirthDate)).toList();
        List<Employee> eldestEmployees = AgeList.subList(0,3);
         return eldestEmployees;

    }


    public static List<Employee> highestSalary(){
        //Asignment 1: highest paid employee
        List<Employee> filteredEmployeeList = listOfEmployees.stream()
                .sorted(Comparator.comparing(Employee :: getSalary).reversed()).toList();

        System.out.println("Employee: " + filteredEmployeeList.get(0).getName() + " Salary: " + filteredEmployeeList.get(0).getSalary());

        return (List<Employee>) filteredEmployeeList.get(0);
    }

    public static Map<String, Long> departmentGroups(){
        Map<String, Long> departmentCount = listOfEmployees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        return departmentCount;
    }

    public static Map<String, Double> calculateAverageSalaryByDepartment() {

        return listOfEmployees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
    }

    public static void calculateEmployeeAges() {
        LocalDate currentDate = LocalDate.of(2025, 8, 27);
        listOfEmployees.forEach(employee -> {
            Period age = Period.between(employee.getBirthDate(), currentDate);
            System.out.println(employee.getName() + ": " + age.getYears() + " years old "+ age.getMonths()+ " months old  "+age.getDays() + " days old");
        });
    }

    public static Map<String, Long> calculateEmployeeAgesInYears() {
        LocalDate currentDate = LocalDate.of(2025, 8, 27);
        Map<String, Long> ageOfEmployees = listOfEmployees.stream()
                .collect(Collectors.toMap(
                        Employee::getName,
                        employee -> (long) Period.between(employee.getBirthDate(), currentDate).getYears()
                ));
        return ageOfEmployees;
    }

    public static List<Employee> filterPayByThreshold() {
        return listOfEmployees.stream().filter(employee -> employee.getSalary() > 1000).toList();
    }

    public static OptionalDouble calculateAverageSalary() {
        Map <String,Long> allAges = calculateEmployeeAgesInYears();
        OptionalDouble averageAge = OptionalDouble.of(allAges.values().stream().mapToLong(Long::intValue).average().getAsDouble());
        return averageAge;
    }

}
