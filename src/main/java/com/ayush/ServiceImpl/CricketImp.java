package com.ayush.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ayush.Entity.Cricket;
import com.ayush.Repository.CricketRepository;
import com.ayush.Service.CricketService;
import com.ayush.Util.CricketTeam;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CricketImp implements CricketService{

	private final CricketRepository repo;
	
	@Override
	public String createATeam(Cricket cricket) {
		repo.save(cricket);
		return "Successfully a Team is Cretaed withNAme: "+cricket.getCricketTeam();
	}

	@Override
	public List<Cricket> findAllTeams() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updateTeam(Integer id,CricketTeam cricketTeam) {
		Cricket cricket=repo.findById(id).get();
		CricketTeam old=cricket.getCricketTeam();
		cricket.setCricketTeam(cricketTeam);
		repo.save(cricket);
		return "Team name changed of id 1, from:"+old+" to:"+cricketTeam;
	}

	@Override
	public Cricket findById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Cricket getByTeamName(CricketTeam cricketTeam) {
		Optional<Cricket> opt=repo.findByCricketTeam(cricketTeam);
		if(opt.isPresent()) {
			Cricket c=opt.get();
			return c;
		}
		return null;
	}

	@Override
	public String deleteTeam(Integer id) {
		Cricket c=repo.findById(id).get();
		c.setIsActive(false);
		repo.save(c);
		return "Team delete with id:"+id;
	}

	@Override
	public String createTeams(Iterable<Cricket> tc) {
		repo.saveAll(tc);
		return "Teams are cretaed successfully";
	}

//	public List<Cricket> getActiveTeam(boolean b){
//		List<Cricket> lc=repo.findByisActive(b);
//		return lc;
//	}
	
	public Cricket getTeamByFavPlayer(String name) {
		return repo.findByPplayer(name);
	}
	
	public long countTeam(Boolean b) {
		long l=repo.countByisActive(b);
		return l;
	}
	
	public boolean checkCity(String name) {
		return repo.existsByCity(name);
	}

	//get all active Team
//	public List<Cricket> getAllActiveTeam(){
//		return repo.findByisActiveTrue();
//	}
	
		//city conaining
	public List<Cricket>  cityContaining(String name){
		return repo.findByCityContaining(name);
	}
	
	public List<Cricket> getTeamByName(CricketTeam team){
		return repo.findByTeam(team);
	}
	
	//pagination
	@Transactional(readOnly = true)
	public Page<Cricket> findByIsActivePage(boolean b,int pageno,int pagesize){
		Pageable pageable=PageRequest.of(pageno-1, pagesize);
		return repo.findByisActive(b,pageable);
	}
}
