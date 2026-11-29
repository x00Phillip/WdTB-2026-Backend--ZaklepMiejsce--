package pl.wsb.zaklepmiejsce.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.zaklepmiejsce.employee.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
