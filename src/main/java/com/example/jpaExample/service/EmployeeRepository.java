package com.example.jpaExample.service;

import  org.springframework.data.jpa.repository.JpaRepository;

import com.example.jpaExample.beans.Employee;

import java.util.List;
public interface EmployeeRepository extends JpaRepository<Employee, Long>
{
	List<Employee> findByRole(String role); // custom finder

}
