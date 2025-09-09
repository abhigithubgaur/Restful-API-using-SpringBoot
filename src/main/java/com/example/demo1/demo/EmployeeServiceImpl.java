package com.example.demo1.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

  @Autowired
  private EmployeeRepositery employeeRepositery;

  @Override
  public String createEmployee(Employee employee) {
    EmployeeEntity employeeEntity = new EmployeeEntity();
    BeanUtils.copyProperties(employee, employeeEntity);

    employeeRepositery.save(employeeEntity);
    // employees.add(employee);
    return "Saved SuccessFully";
  }

  @Override
  public List<Employee> readEmployees() {

    List<EmployeeEntity> employeesList = employeeRepositery.findAll();
    List<Employee> employees = new ArrayList<>();

    for (EmployeeEntity employeeEntity : employeesList) {

      Employee emp = new Employee();
      emp.setId(employeeEntity.getId());
      emp.setName(employeeEntity.getName());
      emp.setEmail(employeeEntity.getEmail());
      emp.setAddress(employeeEntity.getAddress());
      employees.add(emp);
    }
    return employees;
  }

  @Override
  public boolean deleteEmployee(Long id) {
    EmployeeEntity emp = employeeRepositery.findById(id).get();
    employeeRepositery.delete(emp);
    // employees.remove(id);
    return true;
  }

  @Override
  public String updateEmployee(Long id, Employee employee) {

    EmployeeEntity existingEmployee = employeeRepositery.findById(id).get();

    existingEmployee.setName(employee.getName());
    existingEmployee.setEmail(employee.getEmail());
    existingEmployee.setAddress(employee.getAddress());
    employeeRepositery.save(existingEmployee);
    return "Updated SuccessFully";
  }

  @Override
  public Employee getEmployeeById(Long id) {
    EmployeeEntity employeeEntity = employeeRepositery.findById(id).get();

    Employee employee = new Employee();
    BeanUtils.copyProperties(employeeEntity, employee);
    return employee;
  }

}
