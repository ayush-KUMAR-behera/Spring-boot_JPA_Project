package com.ayush;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.ayush.Entity.Add;
import com.ayush.Entity.Cricket;
import com.ayush.Entity.Emp;
import com.ayush.Entity.JobRoles;
import com.ayush.Entity.PLanguage;
import com.ayush.Entity.Phone;
import com.ayush.Entity.PhoneConsumer;
import com.ayush.Entity.Profile;
import com.ayush.Entity.User;
import com.ayush.Repository.AddRepository;
import com.ayush.Repository.CricketRepository;
import com.ayush.Repository.EmpRepository;
import com.ayush.Repository.JobRolesRepository;
import com.ayush.Repository.PLanguageRepository;
import com.ayush.Repository.PhoneConsumerRepository;
import com.ayush.Repository.PhoneRepository;
import com.ayush.Repository.ProfileRepository;
import com.ayush.Repository.UserRepository;
import com.ayush.ServiceImpl.CricketImp;
import com.ayush.Util.CricketTeam;

@SpringBootApplication
public class JpaRev032Application {

   

	public static void main(String[] args) {
	ConfigurableApplicationContext	context=SpringApplication.run(JpaRev032Application.class, args);
		CricketImp cmp=context.getBean(CricketImp.class);
		CricketRepository repo=context.getBean(CricketRepository.class);
//		Cricket c1=new Cricket();
//		c1.setCity("Chenai");
//		c1.setCricketTeam(CricketTeam.CSK);
//		c1.setPplayer("Ms Dhoni");
		
//		Cricket c2=new Cricket();
//		c2.setCity("Mumbai");
//		c2.setCricketTeam(CricketTeam.MI);
//		c2.setPplayer("Rohit Sharma");
		

//		Cricket c3=new Cricket();
//		c3.setCity("KolKata");
//		c3.setCricketTeam(CricketTeam.KKR);
//		c3.setPplayer("Sharukh Khan");
		
//		Iterable<Cricket> ic=Arrays.asList(c1,c2,c3);
//		System.out.println(cmp.createTeams(ic));
	
//	System.out.println(cmp.deleteTeam(2));
	
//	System.out.println(cmp.updateTeam(3, CricketTeam.RPS));
//		System.out.println(cmp.getByTeamName(CricketTeam.RCB));
//		System.out.println(cmp.deleteTeam(3));
//		List<Cricket> cl=cmp.getActiveTeam(true);
//		cl.forEach(System.out::println);
		
//		System.out.println(cmp.getTeamByFavPlayer("Rohit Sharma"));
//		long l=cmp.countTeam(true);
//		System.out.println(l);
		
//		System.out.println(cmp.checkCity("Hydrabad"));
		
//		List<Cricket> ls=cmp.getAllActiveTeam();
//		ls.forEach(System.out::println);
		
//		List<Cricket> cl=cmp.cityContaining("ban");
//		cl.forEach(System.out::println);
		
//		List<Cricket> cl=cmp.getTeamByName(CricketTeam.RCB);
//		cl.forEach(System.out::println);
		
		
		//Pagination
		
//		Pageable pageable=PageRequest.of(1, 2,Sort.by("createAt").descending());
//		Page<Cricket> pg=repo.findAll(pageable);
//		List<Cricket> lc=pg.getContent();
//		lc.forEach(System.out::println);
		
//		Page<Cricket> p=cmp.findByIsActivePage(true, 2, 2);
//		List<Cricket> lc=p.getContent();
//		lc.forEach(System.out::println);
		
		//-->Query By example 
		Cricket c=new Cricket();
//		c.setCricketTeam(CricketTeam.RCB);
//		c.setIsActive(true);
//		Example<Cricket> ec=Example.of(c);
//		List<Cricket> le=repo.findAll(ec);
//		le.forEach(System.out::println);
		
		
		AddRepository arepo=context.getBean(AddRepository.class);
		EmpRepository erepo=context.getBean(EmpRepository.class);
	
//		Emp e=new Emp();
//		e.setName("Kanha");
//		e.setSalary(75000.00);
//		
//		Add a1=new Add();
//		a1.setCity("Khorda");
//		a1.setState("OD");
//		
//		Add a2=new Add();
//		a2.setCity("Noida");
//		a2.setState("Delhi");
//		
//		List<Add> la=Arrays.asList(a1,a2);
//		
//		e.setAddress(la);
//		a1.setEmp(e);
//		a2.setEmp(e);
//		
//		erepo.save(e);
//		arepo.save(a1);
//		arepo.save(a2);
		
//		erepo.findById(4)	;
//		arepo.findById(6);
		
//	Optional<Emp> op=erepo.findById(3);
//	if(op.isPresent()) {
//		Emp e=op.get();
//		System.out.println(e);
//	}
	
		
//		PhoneRepository ph=context.getBean(PhoneRepository.class);
//		PhoneConsumerRepository pc=context.getBean(PhoneConsumerRepository.class);
//		
//		Phone p=new Phone();
//		p.setPid(1l);
//		p.setCompany("Vivo");
//		p.setModelName("V60");
//		p.setPrice(38000.00);
//		
//		PhoneConsumer pc1=new PhoneConsumer();
//		pc1.setCid(2l);
//		pc1.setUsername("Rudra Prasad Bhuyan");
//		pc1.setPhNo(8989898989l);
//		pc1.setPhone(p);
//		
//		PhoneConsumer pc2=new PhoneConsumer();
//		pc2.setCid(3l);
//		pc2.setUsername("Subhankar Rana");
//		pc2.setPhNo(6789468978l);
//		pc2.setPhone(p);
//		
//		ph.save(p);
//		pc.save(pc1);
//		pc.save(pc2);
		
		//@OneTOOne
//		UserRepository urepo=context.getBean(UserRepository.class);
//		ProfileRepository prepo=context.getBean(ProfileRepository.class);
//		
//		User u=new User();
//		Profile p=new Profile();
//		
//		u.setUserName("hydraAyush_18");
//		u.setPassword("Ayush@0237");
//		
//		p.setFollowing("425");
//		p.setFollowers("3024");
//		p.setUser(u);
//		
//		u.setProfile(p);
//		
//		urepo.save(u);
//		

		//@ManyToMany
		PLanguageRepository prepo=context.getBean(PLanguageRepository.class);
		JobRolesRepository jrepo=context.getBean(JobRolesRepository.class);
		
		PLanguage p=new PLanguage();
		JobRoles j=new JobRoles();
		JobRoles j2=new JobRoles();
		p.setName("Java");
		j.setJobRoles("BackendDev");
		j2.setJobRoles("SE");
		
		Set<JobRoles> ps=new HashSet<JobRoles>();
		ps.add(j);
		ps.add(j2);
		
		p.setJs(ps);
		jrepo.save(j);
		jrepo.save(j2);
		prepo.save(p);
		
		System.out.println("... Insert Successfully ...");
		
		
		
		
		
	}
}
