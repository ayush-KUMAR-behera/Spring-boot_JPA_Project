package com.ayush.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Phone {

	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long pid;
	private String company;
	private String modelName;
	private Double price;
	
	@OneToMany(mappedBy = "phone",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	List<PhoneConsumer>  pc;

}
