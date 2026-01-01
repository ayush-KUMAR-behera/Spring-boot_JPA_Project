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
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Emp {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		Integer eid;
		String name;
		Double salary;
		
		@OneToMany(cascade = CascadeType.ALL,mappedBy = "emp",fetch = FetchType.EAGER)
		List<Add> address;
}
