package com.SmartCity.Citizen.entity;

import java.sql.Timestamp;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "Citizen")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Citizen {
	
	@Id
	@Column(name= "id")
	@GeneratedValue(strategy =  GenerationType.AUTO)
	private Long id;
	
	@Column(name = "fname")
	private String firstName;
	
	@Column(name = "mname")
	private String midName;
	
	@Column(name = "lname")
	private String lastName;

	@Column(name="emailId")
	@Email
	private String emailId;
	
	@Column(name ="mobile")
	@Size(min=10,max=10)
	private String mobile;
	
	@Column(name= "aadharNo")
	@Size(min = 12,max=12)
	private String aadharNo;
	
	@Column(name ="createdAt")
	private Timestamp createdAt;

	@Column(name="age")
	@Min(0)
	private Integer age;

	@OneToOne
	@JoinColumn(name = "addressId")
	private Address address;
	
}
