package com.ayush.Entity;

import java.time.LocalDateTime;
import java.time.LocalTime;

import com.ayush.Util.CricketTeam;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Cricket {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer cid;
	@Enumerated(EnumType.STRING)
	@Column(length = 50)
	CricketTeam cricketTeam;
	String city;
	String pplayer;
	Boolean isActive;
	LocalTime createAt;
	LocalTime updateAt;
	
	@PrePersist
	public void createAt() {
		this.createAt=LocalTime.now();
		this.isActive=true;
	}
	
	@PreUpdate
	public void updateAt() {
		this.updateAt=LocalTime.now();
	}
}
