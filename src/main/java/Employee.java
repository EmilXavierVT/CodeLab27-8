import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Employee {
    private String name;
    private java.time.LocalDate birthDate;
    private String department;
    private double salary;


}
