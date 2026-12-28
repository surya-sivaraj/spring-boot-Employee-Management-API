package employee.example.employeeProject.exception;

public class DuplicateEmailException extends RuntimeException{

    public DuplicateEmailException(String name){
        super(name);
    }
}
