package com.tca.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
@Schema(description="Employee Entity/Model")
public class Employee {
	
	    @Id
	    @Schema(description="ID of the Employee")
	    private int id;
	    
	    @Schema(description="Name of the Employee")
	    private String name;
	    
	    @Schema(description="Email of the Employee")
	    private String email;
	    
	    @Schema(description="Department of the Employee")
	    private String department;
	    
	    @Schema(description="Salary of the Employee")
	    private double salary;

}
