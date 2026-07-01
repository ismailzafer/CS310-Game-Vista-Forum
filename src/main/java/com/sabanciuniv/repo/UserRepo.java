package com.sabanciuniv.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sabanciuniv.model.User;

public interface UserRepo extends MongoRepository<User, String>{

	//functionalities
	List<User> findByUserName(String userName);
}
