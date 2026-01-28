package com.kssasarma.models;

import java.util.List;

import com.kssasarma.enums.UserStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
public class Users extends BaseModel {
	private String name;
	private String phoneNumber;
	private String password;
	
	@ManyToMany(mappedBy = "members")
	private List<Groupz> groups;
	
	@Enumerated(EnumType.ORDINAL)
	private UserStatus status;
}
