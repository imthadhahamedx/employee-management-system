package org.demo.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.demo.entity.EmployeeEntity;
import org.demo.model.Employee;
import org.demo.repository.EmployeeRepository;
import org.demo.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final ObjectMapper mapper;


    @Override
    public Employee persist(Employee employee) {
        EmployeeEntity employeeEntity =
                mapper.convertValue(employee, EmployeeEntity.class);
        EmployeeEntity savedEntity = repository.save(employeeEntity);
        return mapper.convertValue(savedEntity, Employee.class);
    }

    @Override
    public List<Employee> retrive() {
        List<EmployeeEntity> allEntity = repository.findAll();

        List<Employee> employeeList = new ArrayList<>();
        allEntity.forEach(employeeEntity -> {
            Employee employee =
                    mapper.convertValue(employeeEntity, Employee.class);
            employeeList.add(employee);
        });
        return employeeList;

    }

    @Override
    public Employee findById(Long id) {
        Optional<EmployeeEntity> byId = repository.findById(id);

        if(byId.isEmpty()){
            return null;
        }

        EmployeeEntity employeeEntity = byId.get();
        return mapper.convertValue(employeeEntity,Employee.class);
    }

    @Override
    public Employee findByFirstName(String firstName) {
        Optional<EmployeeEntity> byFirstName = repository.findByFirstName(firstName);

        if(byFirstName.isEmpty()){
            return null;
        }

        EmployeeEntity employeeEntity = byFirstName.get();
        return mapper.convertValue(employeeEntity,Employee.class);
    }

    @Override
    public String update(Long id, Employee employee) {
        Optional<EmployeeEntity> byId = repository.findById(id);

        if(byId.isEmpty()){
            return null;
        }

        EmployeeEntity employeeEntity = byId.get();
        employeeEntity.setFirstName(employee.getFirstName());
        employeeEntity.setLastName(employee.getLastName());
        employeeEntity.setEmail(employee.getEmail());
        employeeEntity.setDepartmentId(employee.getDepartmentId());
        employeeEntity.setRoleId(employee.getRoleId());
        repository.save(employeeEntity);
        return "Updated Successfully!";
    }

    @Override
    public String delete(Long id) {
        Optional<EmployeeEntity> byId = repository.findById(id);

        if(byId.isEmpty()){
            return null;
        }

        EmployeeEntity employeeEntity = byId.get();
        repository.delete(employeeEntity);
        log.info("Employee {} deleted successfully",id);
        return "Deleted Successfully!";
    }
}
