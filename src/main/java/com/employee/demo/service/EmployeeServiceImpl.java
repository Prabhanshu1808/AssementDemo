package com.employee.demo.service;

import com.employee.demo.Dto.EmployeeDto;
import com.employee.demo.Dto.LoginRequest;
import com.employee.demo.model.Employee;
import com.employee.demo.model.Role;
import com.employee.demo.repo.EmployeeRepo;
import com.employee.demo.security.EmployeeUserDetails;
import com.employee.demo.security.JwtValidator;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepo employeeRepo;
    private final JwtValidator jwtValidator;

    public EmployeeServiceImpl(EmployeeRepo employeeRepo,
                               JwtValidator jwtValidator) {
        this.employeeRepo = employeeRepo;
        this.jwtValidator = jwtValidator;
    }


    public String login(LoginRequest request) {

        Employee employee = employeeRepo
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));


        if (!request.getPassword().equals(employee.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtValidator.generateToken(
                employee.getEmployeeId(),
                employee.getEmployeeEmail(),
                employee.getRole()
        );

        return token;
    }

    public List<EmployeeDto> getEmployeeData() {

        EmployeeUserDetails principal = (EmployeeUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        String employeeEmail = principal.getUsername();

        Employee loggedInEmployee = employeeRepo
                .findByEmail(employeeEmail)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        List<EmployeeDto> response = new ArrayList<>();

        if (loggedInEmployee.getRole() == Role.MANAGER) {

            List<Employee> employees = employeeRepo.findAll();
            for (Employee employee : employees) {
                response.add(mapToDto(employee, generateRandomSalary()));
            }
            return response;
        }

        response.add(mapToDto(loggedInEmployee, generateRandomSalary()));
        return response;
    }

    public EmployeeDto getEmployeeById(Long employeeId) {

        List<Object[]> result = employeeRepo.getEmployeeById(employeeId);

        if (result == null || result.isEmpty()) {
            throw new RuntimeException("employee not found");
        }

        Object[] row = result.getFirst();

        Long id = ((Number) row[0]).longValue();
        String name = (String) row[1];
        String email = (String) row[2];

        return new EmployeeDto(id, name, email, generateRandomSalary());
    }



    public void saveEmployeeInDb(){
        List<Employee> employeeList = new ArrayList<>();

        employeeList.add(new Employee(1L,"HE234", "Saurabh", "saurabh@gmail.com", "testing","address1", Role.EMPLOYEE));
        employeeList.add(new Employee(2L,"GF345", "Suman", "suman@gmail.com", "testing","address2", Role.EMPLOYEE));
        employeeList.add(new Employee(3L,"HF376", "Ravi", "ravi@gmail.com", "testing", "address3", Role.MANAGER));

        employeeRepo.saveAll(employeeList);
    }

    private EmployeeDto mapToDto(Employee employee, double salary) {

        EmployeeDto dto = new EmployeeDto();
        dto.setEmployeeId(employee.getEmployeeId());
        dto.setEmployeeName(employee.getEmployeeName());
        dto.setEmployeeEmail(employee.getEmployeeEmail());
        dto.setSalary(salary);

        return dto;
    }

    private int generateRandomSalary() {
        return ThreadLocalRandom.current().nextInt(10_000, 50_001);
    }
}
