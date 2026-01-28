package com.kssasarma.models;

import com.kssasarma.enums.UserExpenseType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class UserExpense extends BaseModel {

	@ManyToOne
	private Users user;

	@ManyToOne
	private Expense expense;

	@Enumerated(EnumType.ORDINAL)
	private UserExpenseType type;

	private double amount;

}
