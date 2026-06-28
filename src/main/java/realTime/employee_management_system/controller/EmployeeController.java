package realTime.employee_management_system.controller;

import org.springframework.web.bind.annotation.*;
import realTime.employee_management_system.entity.employeeEntity;
import realTime.employee_management_system.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service){
        this.service = service;

    }

    @PostMapping
    public employeeEntity saveEmployee(@RequestBody employeeEntity employee){
        return service.saveEmployee(employee);
    }

    @GetMapping
    public List<employeeEntity> getAllEmployee(){
        return service.getAllEmployees();
    }

    @PutMapping("/{id")
    public employeeEntity updateEmployee(@PathVariable Integer id, @RequestBody employeeEntity employee){
        return service.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id){
        service.deleteEmployee(id);

        return "Employee deleted successfully !";
    }



}

