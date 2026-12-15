package com.tca.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Employee implements Serializable {
	
	    @Id	
	    private int id;
	    
	    private String name;
	    
	    private String email;
	    
	    private String department;
	    
	    private double salary;

}
