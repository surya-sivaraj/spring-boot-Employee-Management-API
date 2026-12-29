package employee.example.employeeProject.Models;


import jakarta.validation.constraints.*;
import lombok.Data;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;


import java.time.LocalDate;

@Document("employees")
@Data
public class Employee {

    @Id
    private String id;

    @NotBlank(message = "name is required")
    @Size(min = 3 , max = 50 , message = "Name must be between 3 and 50 characters")
    private String name;
    @Indexed(unique = true)
    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email format")
    private String email;
    @NotBlank(message = "department is required")
    private String department;
    @NotBlank(message = "designation is required")
    private String designation;
    @NotNull(message = "salary is required")
    @Positive(message = "Salary must be greater than zero")
    private Double salary;
    @NotNull(message = "date is required")
    @PastOrPresent(message = "joining date cannot be in the future")
    private LocalDate joiningDate;
    private Boolean active = true;


}
