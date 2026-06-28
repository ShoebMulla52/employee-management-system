package realTime.employee_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import realTime.employee_management_system.entity.employeeEntity;

public interface EmployeeRepository extends JpaRepository<employeeEntity, Integer> {
}
