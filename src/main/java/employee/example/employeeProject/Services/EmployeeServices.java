package employee.example.employeeProject.Services;

import employee.example.employeeProject.Models.Employee;
import employee.example.employeeProject.Repository.EmployeeRepository;
import employee.example.employeeProject.dto.EmployeeRequestDto;
import employee.example.employeeProject.dto.EmployeeResponseDto;
import employee.example.employeeProject.dto.EmployeeUpdateDto;
import employee.example.employeeProject.exception.DuplicateEmailException;
import employee.example.employeeProject.exception.EmployeeNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class EmployeeServices {

    @Autowired
    private EmployeeRepository employeeRepository;

    public EmployeeResponseDto createEmployee(EmployeeRequestDto dto){
        if(employeeRepository.findByEmail(dto.getEmail()).isPresent()){
            throw new DuplicateEmailException( "Employee email already exists");
        }
//        try {
//            Thread.sleep(8000);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            throw new IllegalStateException("Request interrupted", e);
//        }
        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setDesignation(dto.getDesignation());
        employee.setJoiningDate(dto.getJoiningDate());
        employee.setSalary(dto.getSalary());

        Employee saveEmployee = employeeRepository.save(employee);
        return maptoResponseDto(saveEmployee);
    }

    public List<EmployeeResponseDto> getAllEmployees(){
        return employeeRepository.findAll()
                .stream()
                .map(this::maptoResponseDto)
                .toList();
    }

    public EmployeeResponseDto getEmployeeById(String id){
        Employee getemployee =  employeeRepository.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Employee not found"));
        return maptoResponseDto(getemployee);
    }

//    public Employee updateEmployee(Employee employee){
//        return employeeRepository.save(employee);
//    }

    public void deleteEmployee(String id){
         if(!employeeRepository.existsById(id)){
             throw new EmployeeNotFoundException("Employee not found");
         }

        employeeRepository.deleteById(id);
    }

    //search by department

    public List<EmployeeResponseDto> searchBydeparment(String dept){
        return employeeRepository.findByDepartmentIgnoreCase(dept)
                .stream()
                .map(this::maptoResponseDto)
                .toList();
    }

    public List<EmployeeResponseDto> findActiveEmployees(){
        return employeeRepository.findByActiveTrue()
                .stream()
                .map(this::maptoResponseDto)
                .toList();
    }

    public EmployeeResponseDto updateEmployee(String id, EmployeeUpdateDto incoming) {

        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found"));
         var Optional = employeeRepository.findByEmail(existing.getEmail());

         if(Optional.isPresent()){
             throw new DuplicateEmailException("Employee email already exists");
         }

        if (incoming.getName() != null)
            existing.setName(incoming.getName());

        if (incoming.getEmail() != null) {

            var emailOwner = employeeRepository.findByEmail(incoming.getEmail());

            if (emailOwner.isPresent() &&
                    !emailOwner.get().getId().equals(existing.getId())) {

                throw new DuplicateEmailException("Employee email already exists");
            }

            existing.setEmail(incoming.getEmail());
        }

        if (incoming.getDepartment() != null)
            existing.setDepartment(incoming.getDepartment());

        if (incoming.getDesignation() != null)
            existing.setDesignation(incoming.getDesignation());

        if (incoming.getSalary() != null)
            existing.setSalary(incoming.getSalary());

        if (incoming.getJoiningDate() != null)
            existing.setJoiningDate(incoming.getJoiningDate());

        Employee updateEmployee =  employeeRepository.save(existing);

        return maptoResponseDto(updateEmployee);
    }

    public EmployeeResponseDto deactivateEmployee(String id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found"));

        employee.setActive(false);

        Employee deactivateEmployee =  employeeRepository.save(employee);
        return maptoResponseDto(deactivateEmployee);
    }


    private EmployeeResponseDto maptoResponseDto(Employee employee){
        EmployeeResponseDto employeeResponse = new EmployeeResponseDto();
        employeeResponse.setId(employee.getId());
        employeeResponse.setName(employee.getName());
        employeeResponse.setEmail(employee.getEmail());
        employeeResponse.setDepartment(employee.getDepartment());
        employeeResponse.setDesignation(employee.getDesignation());
        employeeResponse.setJoiningDate(employee.getJoiningDate());
        employeeResponse.setSalary(employee.getSalary());
        employeeResponse.setActive(employee.getActive());
        return  employeeResponse;


    }
}
