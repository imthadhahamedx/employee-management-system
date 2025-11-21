package org.demo.service;

import org.demo.model.Employee;

import java.util.List;

public interface EmployeeService {
    Employee persist(Employee employee);

    List<Employee> retrive();

    Employee findById(Long id);

    Employee findByFirstName(String firstName);

    String update(Long id,Employee employee);

    String delete(Long id);

}
