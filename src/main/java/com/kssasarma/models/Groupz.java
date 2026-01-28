package com.kssasarma.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Groupz extends BaseModel {
	private String name;
	
	@ManyToOne
	private Users createdBy;
	private String description;
	
	@ManyToMany
	private List<Users> members;

}
