package employee.example.employeeProject.Services;

import employee.example.employeeProject.Models.Employee;
import employee.example.employeeProject.Repository.EmployeeRepository;
import employee.example.employeeProject.dto.EmployeeRequestDto;
import employee.example.employeeProject.dto.EmployeeResponseDto;
import employee.example.employeeProject.exception.DuplicateEmailException;
import employee.example.employeeProject.exception.EmployeeNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

import java.util.List;

@Service
public class EmployeeServices {

    @Autowired
    private EmployeeRepository employeeRepository;

    public EmployeeResponseDto createEmployee(EmployeeRequestDto dto){
        if(employeeRepository.findByEmail(dto.getEmail()).isPresent()){
            throw new DuplicateEmailException( "Employee email already exists");
        }
        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setDesignation(dto.getDesignation());
        employee.setJoiningDate(dto.getJoiningDate());
        employee.setSalary(dto.getSalary());
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(String id){
        return employeeRepository.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Employee not found"));
    }

//    public Employee updateEmployee(Employee employee){
//        return employeeRepository.save(employee);
//    }

    public void deleteEmployee(String id){
        employeeRepository.deleteById(id);
    }

    //search by department

    public List<Employee> searchBydeparment(String dept){
        return employeeRepository.findByDepartment(dept);
    }

    public List<Employee> findActiveEmployees(){
        return employeeRepository.findByActiveTrue();
    }

    public Employee updateEmployee(String id, Employee incoming) {

        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Employee not found"));

        if (incoming.getName() != null)
            existing.setName(incoming.getName());

        if (incoming.getEmail() != null)
            existing.setEmail(incoming.getEmail());

        if (incoming.getDepartment() != null)
            existing.setDepartment(incoming.getDepartment());

        if (incoming.getDesignation() != null)
            existing.setDesignation(incoming.getDesignation());

        if (incoming.getSalary() != null)
            existing.setSalary(incoming.getSalary());

        if (incoming.getJoiningDate() != null)
            existing.setJoiningDate(incoming.getJoiningDate());

        return employeeRepository.save(existing);
    }

    public Employee deactivateEmployee(String id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found"));

        employee.setActive(false);

        return employeeRepository.save(employee);
    }


    public EmployeeResponseDto maptoResponseDto(Employee employee){
        EmployeeResponseDto employeeResponse = new EmployeeResponseDto();
        employeeResponse.setId(employee.getId());
        employeeResponse.setName(employee.getName());
        employeeResponse.setName(employee.getEmail());
        employeeResponse.setDepartment(employee.getDepartment());
        employeeResponse.setDesignation(employee.getDesignation());
        employeeResponse.setJoiningDate(employee.getJoiningDate());
        employeeResponse.setSalary(employee.getSalary());
        employeeResponse.setActive(employee.getActive());
        return  employeeResponse;


    }
}
