package employee.example.employeeProject.Models;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import java.time.LocalDate;

@Document("employees")
@Data
public class Employee {

    @Id
    private String id;
    @NotBlank(message = "name is required")
    private String name;
    @Email(message = "Invalid email format")
    private String email;
    @NotBlank(message = "department is required")
    private String department;
    @NotBlank(message = "designation is required")
    private String dedignation;
    @NotBlank(message = "salary is required")
    private Double salary;
    @NotBlank(message = "date is required")
    private LocalDate joiningDate;
    private Boolean active = true;


}
