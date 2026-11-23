package com.tca.api;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tca.entity.Employee;
import com.tca.exception.EmployeeAlreadyExistException;
import com.tca.exception.EmployeeNotFoundException;
import com.tca.service.EmployeeService;

@RestController
public class EmployeeRestController 
{
	@Autowired
	private EmployeeService service;
	
	private static final Logger logger=LoggerFactory.getLogger(EmployeeRestController.class);
	
	
	@GetMapping(value="/employee/{id}", produces={"application/json","application/xml"})
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id)
	{
		logger.info("GET /employee/{} - Request Received",id);
		int a=10/0;

		Employee emp = service.fetchEmployeeById(id);  // emp <---- service layer <-- repo layer
		
		if(emp==null)
		{
			logger.warn("GET /employee/{} - Employee Not Found",id);

			throw new EmployeeNotFoundException("Employee with empno:" + id + " does not Exist !");
			//return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		else
		{
			logger.info("GET /employee/{} - Employee Found: {}",id,emp.getName());

			return new ResponseEntity<>(emp, HttpStatus.OK);
		}
	}
	
	
	@GetMapping(value="/employees", produces={"application/json","application/json"})
	public ResponseEntity<List<Employee>> getAllEmployees()
	{
		logger.info("GET /employees Fetching all Employees");
		List<Employee> emps = service.fetchAllEmployee();
		
		if(emps.isEmpty())
		{
			logger.warn("GET /employees No Employee Found in Database");

			throw new EmployeeNotFoundException("Employee data not yet Avaiable !!");
			//return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		else
		{
			logger.info("GET /employees Total Employees Fetched",emps.size());
			logger.debug("GET /employees Employee List: {}",emps);

			return new ResponseEntity<>(emps, HttpStatus.OK);
		}
	}
	
	
	@PostMapping(value = "/add",
	        consumes = {"application/xml", "application/json"},
	        produces = {"application/xml", "application/json"})

	public ResponseEntity<Employee> addEmployee(@RequestBody Employee emp) {

	    logger.info("Received request to add employee");

	    logger.debug("Employee details received: {}", emp);

	    Employee updatedEmp = service.saveEmployee(emp);

	    if (updatedEmp == null) {

	        logger.warn("Employee already exists with ID: {}", emp.getId());

	        throw new EmployeeAlreadyExistException(
	                "Employee with empno:" + emp.getId() + " is already Present !!");
	    }
	    else {

	        logger.info("Employee created successfully with ID: {}", updatedEmp.getId());

	        return new ResponseEntity<>(updatedEmp, HttpStatus.CREATED);
	    }
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> removeEmployee(@PathVariable Integer id) {

	    logger.info("Received request to delete employee with ID: {}", id);

	    logger.debug("Calling service to delete employee with ID: {}", id);

	    boolean status = service.removeEmployee(id);

	    if (status) {

	        logger.info("Employee deleted successfully with ID: {}", id);

	        return new ResponseEntity<>("Employee is Deleted !!!", HttpStatus.OK);
	    }
	    else {

	        logger.warn("Employee not found with ID: {}", id);

	        throw new EmployeeNotFoundException(
	                "Employee with empno :" + id + " is not present to Delete");
	    }
	}
	
	@PutMapping("/update")
	public ResponseEntity<Employee> modifyEmployee(@RequestBody Employee emp) {

	    logger.info("Received request to update employee");

	    logger.debug("Employee details received for update: {}", emp);

	    Employee updatedEmp = service.updateEmployee(emp);

	    if (updatedEmp == null) {

	        logger.warn("Employee not found with ID: {}", emp.getId());

	        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	    }
	    else {

	        logger.info("Employee updated successfully with ID: {}", updatedEmp.getId());

	        return new ResponseEntity<>(updatedEmp, HttpStatus.OK);
	    }
	}
	
	@PatchMapping("/update/{id}")
	public ResponseEntity<Employee> modifyEmployee(
	        @RequestBody Map<String, Object> fieldMap,
	        @PathVariable Integer id) {

	    logger.info("Received request to partially update employee with ID: {}", id);

	    logger.debug("Fields received for update: {}", fieldMap);

	    Employee updatedEmp = service.updateEmployeeById(fieldMap, id);

	    if (updatedEmp == null) {

	        logger.warn("Employee not found with ID: {}", id);

	        throw new EmployeeNotFoundException(
	                "Employee with empno :" + id + " is not present to Update ");
	    }
	    else {

	        logger.info("Employee partially updated successfully with ID: {}",
	                updatedEmp.getId());

	        return new ResponseEntity<>(updatedEmp, HttpStatus.OK);
	    }
	}
}












