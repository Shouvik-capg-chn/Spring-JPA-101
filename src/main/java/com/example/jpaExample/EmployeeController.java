package com.example.jpaExample;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.jpaExample.beans.Employee;
import com.example.jpaExample.service.EmployeeRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;


@RestController
@RequestMapping("employees")

public class EmployeeController
{
	@Autowired
	private EmployeeRepository repo;
	
	//GET all employees
	
	@Operation(summary = "Fetch all employee records.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Successful operation", content = @Content(schema = @Schema(implementation = Employee.class))) 
			})
	
	
	@GetMapping 
	public ResponseEntity<List<Employee>>getEmployees()
	{
		List<Employee> employees = repo.findAll();
		return new ResponseEntity<>(employees, HttpStatus.OK);
		
	}
	
	@Operation(summary = "Add employees here")
	@PostMapping
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee)
	{
		try 
		{
			Employee emp = repo.save(employee);
			return new ResponseEntity<>(emp, HttpStatus.CREATED);
 
		} 
		catch (IllegalArgumentException e)
		{
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		} 
		catch (Exception e)
		{
			System.out.println(e);
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	// GET employee by ID
	 @GetMapping("/{id}")
	 
	 public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) throws RuntimeException
	 {
			Employee emp1 = repo.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found"));
			return ResponseEntity.ok(emp1);
			//			try {
//					emp1 = repo.findById(id).orElse(null);
//					if (emp1 == null)
//					{
//					throw new RuntimeException("Employee Not Found");
//					}
//					return ResponseEntity.ok(emp1);
//				} 
//			catch (Exception e)
//			{
//				System.out.println(e);
//				return new ResponseEntity<>(null, HttpStatus.NOT_FOUND); // here we will return only null but we have to
//																			// return the error!
//			}
		}
	 
	 
	 // GET employees by role
	 @GetMapping("/role/{role}")
	 public ResponseEntity<List<Employee>> getByRole(@PathVariable String role)
	 {
		 List<Employee> employees = repo.findByRole(role);
		 return new ResponseEntity<>(employees, HttpStatus.OK);
	 }
	 
//	 // POST add new employee
//	 @PostMapping
//	 public ResponseEntity<Employee> create(@RequestBody Employee emp)
//	 {
//		try
//		{
//			Employee savedEmp = repo.save(emp);
//			return new ResponseEntity<>(savedEmp,HttpStatus.CREATED);
//			
//		}
//		catch (IllegalArgumentException e)
//		{
//			//log.error(e); ---> here, the errors & exceptions are kept in error log files
//			return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
//		}
//		catch(Exception e)
//		{
//			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
//		}
//	 }
	 
	 // PUT update employee
	 @PutMapping("/{id}")
	 public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee newEmp)
	 {
		 //Simple approach (Approach -1 )
		 
//		 Employee emp1 = repo.findById(id).orElse(null);
//		 if(emp1 == null)
//		 {
//			 throw new RuntimeException("Employee not found");
//		 }
//		 emp1.setName(newEmp.getName());
//		 emp1.setRole(newEmp.getRole());
//		 repo.save(emp1);
		 
		 // Approach with map ---> (Approach 2)
		 return repo.findById(id)
				 .map(emp -> {
					 emp.setName(newEmp.getName());
					 emp.setRole(newEmp.getRole());
					 Employee updatedEmp = repo.save(emp);
					 return new ResponseEntity<>(updatedEmp, HttpStatus.OK);
				 }).orElseThrow(() -> new RuntimeException("Employee not found"));
	 }
	 
	// DELETE employee
	 @DeleteMapping("/{id}")
	 public ResponseEntity<String> delete(@PathVariable Long id)
	 {
		 if(!repo.existsById(id))
		 {
			 return new ResponseEntity<>("Employee Not Found", HttpStatus.NOT_FOUND);
		 }
		 repo.deleteById(id);
		 return new ResponseEntity<>("Deleted employee with ID: " + id, HttpStatus.OK);
		 
	 }
}





























































 
/*import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.example.jpaExample.beans.Employee;
import com.example.jpaExample.service.EmployeeRepository;

import exceptions.EmployeeNotFoundException;
 
@RestController
@RequestMapping("employees")
public class EmployeeController {
	@Autowired
	private EmployeeRepository repo;
 
	// GET all employees
	@GetMapping
	public List<Employee> getEmployees() {
		return repo.findAll();
	}
 
//	@GetMapping("/{id}")
//	public Employee getEmployeeById(@PathVariable Long id) {
//		// Option 1
//		Employee emp1 = null;
//		try {
//			emp1 = repo.findById(id).orElse(null);
//			if (emp1 == null) {
//				throw new RuntimeException("Employee not found");
//			}
//			return emp1;
//		} catch (Exception e) {
//			System.out.println(e);
//			return null;
//		}
//	}
	
	
	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable Long id) {
	    return repo.findById(id)
	               .orElseThrow(() -> new EmployeeNotFoundException(id));
	}
 
 
	@PostMapping
	public Employee createEmployee(@RequestBody Employee employee) {
		try {
			return repo.save(employee);
		} catch (IllegalArgumentException e) {
			System.out.println(e);
			return null;
		} catch (Exception e) {
			System.out.println(e);
			return null;
		}
	}
 
	// PUT update employee
	@PutMapping("/{id}")
	public Employee update(@PathVariable Long id, @RequestBody Employee newEmp) {
		// Option 1
//		Employee emp1 = repo.findById(id).orElse(null);
//		if (emp1 == null) {
//			throw new RuntimeException("Employee not found");
//		}
//		emp1.setEmployee_name(newEmp.getEmployee_name());
//		emp1.setEmployee_role(newEmp.getEmployee_role());
//		repo.save(emp1);
// return repo.save(emp1);
 
		// Option 2
		return repo.findById(id).map(emp -> {
			emp.setName(newEmp.getName());
			emp.setRole(newEmp.getRole());
			return repo.save(emp);
		}).orElseThrow(() -> new RuntimeException("Employee not found"));
	}
 
}*/



























//package com.example.jpaExample;


