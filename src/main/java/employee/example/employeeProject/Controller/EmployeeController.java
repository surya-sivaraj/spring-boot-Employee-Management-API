package employee.example.employeeProject.Controller;


import employee.example.employeeProject.Models.Employee;
import employee.example.employeeProject.Repository.EmployeeRepository;
import employee.example.employeeProject.Services.EmployeeServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {
    @Autowired
    private EmployeeServices employeeServices;

    @Autowired
    private EmployeeRepository employeeRepository;

    @PostMapping("/create")
    public ResponseEntity<?> createEmployee(@RequestBody Employee employee){
        var optional = employeeRepository.findByEmail(employee.getEmail());
        if(!optional.isEmpty()){
            return new ResponseEntity<>("employee email is already Exits",HttpStatus.CONFLICT);
        }
        return new ResponseEntity<>(employeeServices.createEmployee(employee) , HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Employee>> getAllEmployees(){
        return new ResponseEntity<>(employeeServices.getAllEmployees() , HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public  ResponseEntity<?> getEmployeeById(@PathVariable String id){
        try{
            return  new ResponseEntity<>(employeeServices.getEmployeeById(id),HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("",HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable String id,
            @RequestBody Employee incoming) {

        return employeeRepository.findById(id)
                .map(existing -> {
                    if (incoming.getName() != null) existing.setName(incoming.getName());
                    if (incoming.getEmail() != null) existing.setEmail(incoming.getEmail());
                    if (incoming.getDepartment() != null) existing.setDepartment(incoming.getDepartment());
                    if (incoming.getDedignation() != null) existing.setDedignation(incoming.getDedignation());
                    if (incoming.getSalary() != null) existing.setSalary(incoming.getSalary());
                    if (incoming.getJoiningDate() != null) existing.setJoiningDate(incoming.getJoiningDate());
                    if (incoming.getActive() != null) existing.setActive(incoming.getActive());

                    return ResponseEntity.ok(employeeRepository.save(existing));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable String id){
        employeeServices.deleteEmployee(id);
    }

    //search By department
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> findByDeparment(@RequestParam(name = "dept") String department){
        return new ResponseEntity<>(employeeRepository.findByDepartment(department) , HttpStatus.OK);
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

    @GetMapping("/active1")
    public ResponseEntity<List<Employee>> findEmployeeIsActive1(){
        return new ResponseEntity<>(employeeRepository.findByActiveTrue(),HttpStatus.OK);
    }
    //deactivate the employee
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Employee> deactivateEmployeee(@PathVariable String id){
        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setActive(false);
                    return ResponseEntity.ok(employeeRepository.save(employee));
                }).orElse(ResponseEntity.notFound().build());
    }

}
