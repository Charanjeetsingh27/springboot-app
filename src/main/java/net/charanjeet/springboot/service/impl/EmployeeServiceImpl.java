package net.charanjeet.springboot.service.impl;

import org.springframework.stereotype.Service;

import net.charanjeet.springboot.model.Employee;
import net.charanjeet.springboot.repository.EmployeeRepository;
import net.charanjeet.springboot.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    
	private EmployeeRepository employeeRepository ;
	
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

}
