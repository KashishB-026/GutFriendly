package com.gutfriendly.GutFriendly.model;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

enum AddressType {
	Home, Work, Other;

}

@Entity
@Table(name = "User_Address")
@Data
@NoArgsConstructor
public class UserAddress {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int address_Id;


	@Column(nullable = false)
	private String locality;

	@Enumerated(EnumType.STRING)
	@Column(columnDefinition = "Enum('Home','Work','Other')", nullable = false)
	private AddressType address_type = AddressType.Home;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "pin_code")
	private Pincode pincode;
	
}	
	
	