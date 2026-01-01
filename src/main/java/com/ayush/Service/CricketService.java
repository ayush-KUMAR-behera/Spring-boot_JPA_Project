package com.ayush.Service;

import java.util.List;

import com.ayush.Entity.Cricket;
import com.ayush.Util.CricketTeam;

public interface CricketService {
 
	String createATeam(Cricket cricket);
	String createTeams(Iterable<Cricket> tc);
	List<Cricket> findAllTeams();
	String updateTeam(Integer ID,CricketTeam cricketTeam);
	Cricket findById(Integer id);
	Cricket getByTeamName(CricketTeam cricketTeam);
	String deleteTeam(Integer id);
}
