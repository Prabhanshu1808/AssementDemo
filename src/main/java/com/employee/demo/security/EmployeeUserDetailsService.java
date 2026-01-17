package com.employee.demo.security;

import com.employee.demo.model.Employee;
import com.employee.demo.repo.EmployeeRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class EmployeeUserDetailsService implements UserDetailsService {

    private final EmployeeRepo employeeRepo;

    public EmployeeUserDetailsService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        Employee employee = employeeRepo
                .findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Employee not found: " + email));

        return new EmployeeUserDetails(employee);
    }
}