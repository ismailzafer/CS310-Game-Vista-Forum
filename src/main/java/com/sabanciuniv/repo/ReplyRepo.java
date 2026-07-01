package com.sabanciuniv.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sabanciuniv.model.Reply;

public interface ReplyRepo extends MongoRepository<Reply, String>{

	//functionalities
	List<Reply> findByUserName(String userName);
}
