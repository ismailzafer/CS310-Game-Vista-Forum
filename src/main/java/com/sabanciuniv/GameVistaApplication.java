package com.sabanciuniv;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sabanciuniv.model.User;
import com.sabanciuniv.repo.ReplyRepo;
import com.sabanciuniv.repo.PostRepo;
import com.sabanciuniv.repo.UserRepo;

@SpringBootApplication
public class GameVistaApplication implements CommandLineRunner{

	private static final Logger logger = LoggerFactory.getLogger(GameVistaApplication.class);
	
	@Autowired ReplyRepo replyRepo;
	@Autowired UserRepo userRepo;

	@Autowired PostRepo postRepo;
	
	public static void main(String[] args) {
		SpringApplication.run(GameVistaApplication.class, args);
	}
	
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		//add user
		
		long count = userRepo.count();
		
		if(count == 0) {

			User u1 = new User( "lordmc","15", "123123", "mc@gmail.com", "M");
			User u2 = new User( "aylosu","99", "456456", "maylo@gmail.com", "F");
			User u3 = new User( "rudolph","35", "87654", "rudo@gmail.com", "M");
			
			List<User> usersToSave = new ArrayList<>();
			usersToSave.add(u1);
			usersToSave.add(u2);
			usersToSave.add(u3);
			
			userRepo.insert(usersToSave);
			logger.info("Users added! ");
		}
		
		
		logger.info("Row count: "+ count); 
	}
	
	
}
