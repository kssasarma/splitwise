package com.kssasarma.models;

import com.kssasarma.enums.ExpenseType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Expense extends BaseModel {
	private double amount;
	private String description;

	@Enumerated(EnumType.ORDINAL)
	private ExpenseType expenseType;

	@ManyToOne
	private Users user;
	
	@ManyToOne
	private Groupz group;

}
