package employee.example.employeeProject.Controller;


import employee.example.employeeProject.Models.Employee;

import employee.example.employeeProject.Services.EmployeeServices;
import employee.example.employeeProject.dto.EmployeeRequestDto;
import employee.example.employeeProject.dto.EmployeeResponseDto;
import employee.example.employeeProject.dto.EmployeeUpdateDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @Autowired
    private EmployeeServices employeeServices;


    @PostMapping()
    public ResponseEntity<?> createEmployee(
            @Valid @RequestBody EmployeeRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(employeeServices.createEmployee(dto));
    }

    @GetMapping()
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployees(){
        return new ResponseEntity<>(employeeServices.getAllEmployees() , HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public  ResponseEntity<?> getEmployeeById(@PathVariable String id){
        return ResponseEntity.ok(employeeServices.getEmployeeById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@Valid
            @PathVariable String id,
            @RequestBody EmployeeUpdateDto incoming) {

        return ResponseEntity.ok(employeeServices.updateEmployee(id , incoming));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable String id) {

        employeeServices.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }

    //search By department
    @GetMapping("/search")
    public ResponseEntity<List<EmployeeResponseDto>> findByDeparment(@RequestParam(name = "department") String department){
        return new ResponseEntity<>(employeeServices.searchBydeparment(department) , HttpStatus.OK);
    }

    //GetAllUsersis the User is active
//    @GetMapping("/active")
//    public ResponseEntity<List<Employee>> findEmployeeIsActive(){
//        List<Employee> activeEmployee = employeeRepository.findAll()
//                .stream()
//                .filter(employee -> Boolean.TRUE.equals(employee.getActive()))
//                .toList();
//        return new ResponseEntity<>(activeEmployee
//        ,HttpStatus.OK);
//    }

    @GetMapping("/active")
    public ResponseEntity<List<EmployeeResponseDto>> findEmployeeIsActive1(){
        return new ResponseEntity<>(employeeServices.findActiveEmployees(),HttpStatus.OK);
    }
    //deactivate the employee
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<?> deactivateEmployee(@PathVariable String id) {
     return ResponseEntity.ok(employeeServices.deactivateEmployee(id));

    }

}
