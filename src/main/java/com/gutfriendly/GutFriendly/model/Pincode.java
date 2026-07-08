package com.gutfriendly.GutFriendly.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@NoArgsConstructor
public class Pincode {
	@Id
	private String pin_code;
	
	@Column(nullable=false)
	private String city;
	
	@Column(nullable=false)
	private String state;

}