package com.cognizant.or_mapping;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.cognizant.or_mapping.model.Department;
import com.cognizant.or_mapping.model.Employee;
import com.cognizant.or_mapping.service.DepartmentService;
import com.cognizant.or_mapping.service.EmployeeService;
import com.cognizant.or_mapping.service.SkillService;

@SpringBootApplication
public class OrMappingApplication implements CommandLineRunner {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private SkillService skillService;

    public static void main(String[] args) {
        SpringApplication.run(OrMappingApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        //testGetEmployee();
        testAddEmployee();
        // testUpdateEmployee();
    }

    private void testGetEmployee() {

        System.out.println("--------------- Employee Details ----------------");

        Employee employee = employeeService.get(1);

        System.out.println(employee);

        System.out.println(employee.getDepartment());
    }

    private void testAddEmployee() {

        Employee employee = new Employee();

        employee.setName("Ramesh");
        employee.setSalary(65000);
        employee.setPermanent(true);
        employee.setDateOfBirth(new java.util.Date());

        Department department = departmentService.get(1);

        employee.setDepartment(department);

        employeeService.save(employee);

        System.out.println(employee);
    }

    private void testUpdateEmployee() {

        Employee employee = employeeService.get(1);

        Department department = departmentService.get(2);

        employee.setDepartment(department);

        employeeService.save(employee);

        System.out.println(employee);
    }
}