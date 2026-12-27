package employee.example.employeeProject.Services;

import employee.example.employeeProject.Models.Employee;
import employee.example.employeeProject.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmployeeServices {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee createEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(String id){
        return employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found"));
    }

    public Employee updateEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(String id){
        employeeRepository.deleteById(id);
    }

    //search by department

//    public List<?> searchBydeparment(String dept){
//        return employeeRepository.findByDepartment(dept);
//    }
}
