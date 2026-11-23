package com.tca.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tca.advice.GlobalExceptionHandler;
import com.tca.entity.Employee;
import com.tca.repository.EmployeeRepository;

@Service("empService")
public class EmployeeServiceImpl implements EmployeeService 
{
	@Autowired 
	private EmployeeRepository repo;
	
	private static final Logger logger =
	        LoggerFactory.getLogger(GlobalExceptionHandler.class);
	
	@Override
	public Employee fetchEmployeeById(Integer id) {

	    logger.info("Fetching employee with ID: {}", id);

	    logger.debug("Calling repository to find employee with ID: {}", id);

	    Optional<Employee> opt = repo.findById(id);

	    if (opt.isPresent()) {

	        logger.info("Employee found successfully with ID: {}", id);

	        return opt.get();
	    }
	    else {

	        logger.warn("Employee not found with ID: {}", id);

	        return null;
	    }
	}


	@Override
	public List<Employee> fetchAllEmployee() {

	    logger.info("Fetching all employees");

	    logger.debug("Calling repository to fetch all employee records");

	    List<Employee> employees = repo.findAll();

	    logger.info("Total employees fetched: {}", employees.size());

	    return employees;
	}

	@Override
	public Employee saveEmployee(Employee emp) {

	    logger.info("Request received to save employee");

	    logger.debug("Checking whether employee already exists with ID: {}", emp.getId());

	    if (repo.existsById(emp.getId())) {

	        logger.warn("Employee already exists with ID: {}", emp.getId());

	        return null;
	    }
	    else {

	        Employee savedEmp = repo.save(emp);

	        logger.info("Employee saved successfully with ID: {}", savedEmp.getId());

	        return savedEmp;
	    }
	}
	
	@Override
	public boolean removeEmployee(Integer id) {

	    logger.info("Request received to delete employee with ID: {}", id);

	    logger.debug("Checking whether employee exists with ID: {}", id);

	    if (repo.existsById(id)) {

	        repo.deleteById(id);

	        logger.info("Employee deleted successfully with ID: {}", id);

	        return true;
	    }
	    else {

	        logger.warn("Employee not found with ID: {}", id);

	        return false;
	    }
	}
	
	@Override
	public Employee updateEmployee(Employee emp) {

	    logger.info("Request received to update employee with ID: {}", emp.getId());

	    logger.debug("Checking whether employee exists with ID: {}", emp.getId());

	    if (repo.existsById(emp.getId())) {

	        Employee updatedEmp = repo.save(emp);

	        logger.info("Employee updated successfully with ID: {}", updatedEmp.getId());

	        return updatedEmp;
	    }
	    else {

	        logger.warn("Employee not found with ID: {}", emp.getId());

	        return null;
	    }
	}
	
	
	@Override
	public Employee updateEmployeeById(Map<String, Object> fieldMap, Integer id) {

	    logger.info("Request received to partially update employee with ID: {}", id);

	    logger.debug("Checking whether employee exists with ID: {}", id);

	    if (repo.existsById(id)) {

	        logger.debug("Employee found. Extracting update fields");

	        Double sal = (Double) fieldMap.get("sal");

	        Integer deptno = (Integer) fieldMap.get("deptno");

	        logger.debug("Updating employee salary and department");

	        int noOfRowsAffected = repo.partialUpadteEmployee(sal, deptno, id);

	        if (noOfRowsAffected == 0) {

	            logger.warn("No rows affected while updating employee with ID: {}", id);

	            return null;
	        }
	        else {

	            Employee updatedEmp = repo.findById(id).get();

	            logger.info("Employee partially updated successfully with ID: {}", id);

	            return updatedEmp;
	        }
	    }
	    else {

	        logger.warn("Employee not found with ID: {}", id);

	        return null;
	    }
	}
	
}







