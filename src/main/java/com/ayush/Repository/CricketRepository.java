package com.ayush.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ayush.Entity.Cricket;
import com.ayush.Util.CricketTeam;

public interface CricketRepository  extends JpaRepository<Cricket, Integer>{
	Optional<Cricket> findByCricketTeam(CricketTeam cricketTeam);
//	List<Cricket> findByisActive(boolean b);
	Cricket findByPplayer(String name);
	long countByisActive(Boolean b);
	boolean existsByCity(String name);
//	List<Cricket> findByisActiveTrue();
	
	List<Cricket> findByCityContaining(String city);
	
	@Query("SELECT c FROM Cricket c WHERE c.cricketTeam = :team")
	List<Cricket> findByTeam(@Param("team") CricketTeam team);
	
	//pagination
	Page<Cricket> findByisActive(boolean b,Pageable pageable);


}
