package Com.javagudies.ems.Service;

import java.util.List;
import Com.javagudies.ems.dto.EmployeeDto;

public interface EmployeeService {

    EmployeeDto createEmployee(EmployeeDto employeeDto);

    EmployeeDto getEmployeeById(Long employeeId);

    List<EmployeeDto> getAllEmployees();   
    
    EmployeeDto updateEmployee(Long employeId, EmployeeDto updatedEmployee);
    
    void dleteEmployee(Long employeeId);
}
