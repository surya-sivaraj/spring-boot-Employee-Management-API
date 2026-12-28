package employee.example.employeeProject.dto;


import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;

@Data
public class EmployeeResponseDto {

    private String id;

    private String name;

    private String email;

    private String department;

    private String designation;

    private Double salary;

    private LocalDate joiningDate;
    private Boolean active;
}
