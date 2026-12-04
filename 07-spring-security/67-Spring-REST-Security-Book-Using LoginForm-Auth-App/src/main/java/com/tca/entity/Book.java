package com.tca.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="Books")
public class Book {
	
	@Id
	private Integer id;
	
	private String title;
	
	private Double price;

}
