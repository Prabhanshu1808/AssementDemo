package com.employee.demo.controller;

import com.employee.demo.Dto.EmployeeDto;
import com.employee.demo.Dto.LoginRequest;
import com.employee.demo.Dto.ResponseData;
import com.employee.demo.service.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {


    @Autowired
    private EmployeeServiceImpl employeeService;

    @PostMapping("/save")
    private void saveEmployeeInDb(){
        employeeService.saveEmployeeInDb();
    }

    @PostMapping(value = "/login")
    private ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        try {
            String token = employeeService.login(loginRequest);
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseData(token, true, "login success"));
        }catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseData(null, false, "there is some error"));
        }
    }

    @GetMapping(value = "/getDetails")
    private ResponseEntity<?> getEmployeeDetails(){
        try {
            List<EmployeeDto> employeeDtoList = employeeService.getEmployeeData();
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseData(employeeDtoList, true, "employee fetched"));
        }catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseData(null, false, "there is some error"));
        }
    }

    @GetMapping(value = "/getEmployee/{Id}")
    private ResponseEntity<?> getEmployeeDetails(@PathVariable Long Id){
        try {
            EmployeeDto employeeDto = employeeService.getEmployeeById(Id);
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseData(employeeDto, true, "employee fetched"));
        }catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseData(null, false, "there is some error"));
        }
    }


}
