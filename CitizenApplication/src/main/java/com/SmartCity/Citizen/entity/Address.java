package com.SmartCity.Citizen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "Address")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Address {
	
	@Id
	@Column(name="addressId")
	@GeneratedValue(strategy =  GenerationType.AUTO)
	private Long addressId;
	
	@Column(name="street")
	private String street;
	
	@Column(name="city")
	private String city;
	
	@Column(name="pincode")
	@Size(min=7,max=7)
	private String pincode;

	@OneToOne(mappedBy = "address", cascade = CascadeType.ALL, orphanRemoval = true)
	private Citizen citizen;
}
