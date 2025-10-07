package com.example.jpaExample.beans;

import jakarta.persistence.*;

@Entity
public class Employee
{
	@Id  // employee_id is a primary key
	@GeneratedValue(strategy = GenerationType.AUTO) // It will automatically create ID
	private Long employee_id;
	private String name;
	private String role;
	 public Employee()
	 {
		 super();
	 }
	 public Employee(String name, String role)
	 {
	 this.name = name;
	 this.role = role;
	 }
	 
	 // Getters & Setters
	 
	 public Long getId()
	 { 
		 return employee_id;
	 
	 }
	 public void setId(Long id)
	 { 
		 this.employee_id = id; 
	 }
	 public String getName()
	 { 	
		 return name;
	 }
	 public void setName(String name)
	 { 
		 this.name = name;
	 }
	 public String getRole()
	 { 
		 return role; 
	 
	 }
	 public void setRole(String role)
	 { 
		 this.role = role;
	 }
	

}
