package realTime.employee_management_system.service;
import realTime.employee_management_system.entity.employeeEntity

import java.util.List;

public interface EmployeeService {

    employeeEntity saveEmployee(employeeEntity employee);

    List<employeeEntity> getAllEmployees();

    employeeEntity getEmployeeById(Integer id);

    employeeEntity updateEmployee(Integer id, employeeEntity employee);

    void deleteEmployee(Integer id);
}
