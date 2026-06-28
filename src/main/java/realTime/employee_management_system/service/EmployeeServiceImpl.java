package realTime.employee_management_system.service;

import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;
import realTime.employee_management_system.entity.employeeEntity;

import realTime.employee_management_system.repository.EmployeeRepository;
import realTime.employee_management_system.service.EmployeeService;
import realTime.employee_management_system.exception.ResourceNotFoundException;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository){
        this.repository = repository;

    }

    @Override
    public employeeEntity saveEmployee(employeeEntity employee){
        return repository.save(employee);

    }

    @Override
    public List<employeeEntity> getAllEmployees(){
        return repository.findAll();
    }

    @Override
    public employeeEntity getEmployeeById(Integer id){
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    @Override
    public employeeEntity updateEmployee (Integer id, employeeEntity employee){
        employeeEntity existing = getEmployeeById(id);

        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment((employee.getDepartment()));
        existing.setSalary(employee.getSalary());

        return repository.save(existing);
    }

    @Override
    public void deleteEmployee(Integer id){

        employeeEntity employee= getEmployeeById(id);

        repository.delete(employee);
    }


}
