package com.employee.demo.repo;

import com.employee.demo.Dto.EmployeeDto;
import com.employee.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Long> {

    @Query(value = "select * from employee where employee_email = :email", nativeQuery = true)
    Optional<Employee> findByEmail(String email);

    @Query(value = "select * from employee where client_id = :clientId", nativeQuery = true)
    List<Employee> getAllEmployeeByClient(String clientId);

    @Query(value = "select employee_id,employee_name,employee_email from employee where employee_id = :employeeId ", nativeQuery = true)
    List<Object[]> getEmployeeById(@Param("employeeId") Long employeeId);

//    @Query(value = "select new com.employee.demo.Dto.EmployeeDto(e.employeeId,e.employeeName,e.employeeEmail,0.0) from Employee e where e.employeeId = :employeeId")
//    EmployeeDto getEmployeeById(@Param("employeeId") Long employeeId);

}
