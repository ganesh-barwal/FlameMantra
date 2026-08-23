package com.ganesh.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Table (name ="Flame")
@Entity
public class User {
	
	@Id
	@SequenceGenerator(name ="gen1", sequenceName = "user_id_seq", initialValue = 1, allocationSize = 1 )
	@GeneratedValue(generator= "gen1", strategy = GenerationType.SEQUENCE)
	private Long id;
	
	@Column(length = 50)
	private String mail;
	
	@Column(length = 20)
	private String pass;

}
