package com.sabanciuniv.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.sabanciuniv.model.Post;

public interface PostRepo extends MongoRepository<Post, String>{

	//functionalities

	
}
