package com.employee.demo.service;

import com.employee.demo.Dto.EmployeeDto;
import com.employee.demo.Dto.LoginRequest;

import java.util.List;

public interface EmployeeService {

    String login(LoginRequest request);

    List<EmployeeDto> getEmployeeData();

    EmployeeDto getEmployeeById(Long employeeId);

    void saveEmployeeInDb();
}