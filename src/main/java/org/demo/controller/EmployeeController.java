package org.demo.controller;

import lombok.RequiredArgsConstructor;
import org.demo.model.Employee;
import org.demo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employee")
@CrossOrigin
public class EmployeeController {

    private final EmployeeService service;

    @PostMapping()
    Employee persist(@RequestBody Employee employee){
        return service.persist(employee);
    }

    @GetMapping()
    List<Employee> retrive(){
        return service.retrive();
    }

    @GetMapping("/findById/{id}")
    Employee findById(@PathVariable Long id){
        return service.findById(id);
    }

    @GetMapping("/findByFirstName/{firstName}")
    Employee findByFirstName(@PathVariable String firstName){
        return service.findByFirstName(firstName);
    }

    @PutMapping("{id}")
    String update(@PathVariable Long id, @RequestBody Employee employee){
        return service.update(id,employee);
    }

    @DeleteMapping("/{id}")
    String delete(@PathVariable Long id){
        return service.delete(id);
    }
}
