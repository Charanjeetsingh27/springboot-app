package net.charanjeet.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.charanjeet.springboot.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee , Long> {

}
