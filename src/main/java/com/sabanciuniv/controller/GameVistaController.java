package com.sabanciuniv.controller;

import org.springframework.web.bind.annotation.RestController;

import com.sabanciuniv.model.Reply;

import com.sabanciuniv.model.Notification;
import com.sabanciuniv.model.Post;
import com.sabanciuniv.model.User;
import com.sabanciuniv.repo.ReplyRepo;

import com.sabanciuniv.repo.PostRepo;
import com.sabanciuniv.repo.UserRepo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/gamevista")
public class GameVistaController {
	
	@Autowired ReplyRepo replyRepo;
	@Autowired PostRepo postRepo;
	@Autowired UserRepo userRepo;
	
	@Autowired MongoTemplate mongoTemplate;
	
	@GetMapping("/users")
	public List<User> getAllUsers(){
		
		List<User> userList = userRepo.findAll();
		return userList;
		
	}
	@GetMapping("/getAllPost")
	public List<Post> getAllPost(){
		
		List<Post> questionList = postRepo.findAll();
		return questionList;
		
	}
	@GetMapping("/getAllReplies")
	public List<Reply> getAllReplies(){
			
			List<Reply> answerList = replyRepo.findAll();
			return answerList;
			
	}
	

	
	@PostMapping("/insertUser")
	public Notification insertUser(@RequestBody User user) {
		try {
			Query query1 = new Query();
			query1.addCriteria(Criteria.where("userName").is(user.getUserName()));
			
			if(mongoTemplate.findOne(query1, User.class) == null) {
				userRepo.insert(user);
				return new Notification("User added!",LocalDateTime.now());
			}
			return new Notification("User with username " + user.getUserName() + " already exists!",LocalDateTime.now());
		}
		catch(Exception e){   
			return new Notification("User not added!",LocalDateTime.now());
		}
		
	} 
	
	
	@PostMapping("/insertPost")
	public Notification insertPost(@RequestBody Post question) {
		try {
			Query query1 = new Query();
			query1.addCriteria(Criteria.where("userName").is(question.getUserName()));
			
			if(mongoTemplate.findOne(query1, User.class) == null) {
				
				return new Notification("User with username " + question.getUserName() + " does not exist!",LocalDateTime.now());
			}
			else {
				question.setTime(LocalDateTime.now());
				postRepo.insert(question);
				
				return new Notification("Post is saved!",LocalDateTime.now());
				
			}
		}
		catch(Exception e){   
			return new Notification("Post not saved!",LocalDateTime.now());
		}
		
	}
	
	@GetMapping("/getAllPostsOfaUser/{userName}")
	public List<Post> getAllPostsOfaUser(@PathVariable String userName){
		
		
		Query query1 = new Query();
		query1.addCriteria(Criteria.where("userName").is(userName));

		List<Post> questionList = mongoTemplate.find(query1, Post.class);
		return questionList;
		
	}
	
	@PostMapping("/insertReply")
	public Notification insertReply(@RequestBody Reply reply) {
		try {
			
			Query query1 = new Query();
			query1.addCriteria(Criteria.where("userName").is(reply.getUserName()));		
			Query query2 = new Query();
			query2.addCriteria(Criteria.where("id").is(reply.getPostId()));

			
			if(mongoTemplate.findOne(query1, User.class) == null) {
				return new Notification("User with username " + reply.getUserName() + " does not exist!",LocalDateTime.now());
			}
			else if(mongoTemplate.findOne(query2, Post.class) == null) {
				return new Notification("Post does not exist!",LocalDateTime.now());
			}
			reply.setTime(LocalDateTime.now());
			replyRepo.insert(reply);
			return new Notification("Reply is saved!",LocalDateTime.now());
		}
		
		catch(Exception e){
			
			return new Notification("Reply not saved!",LocalDateTime.now());
		}
		
	}
	
	
	@DeleteMapping("/deletePost/{id}")
	public Notification deletePost(@PathVariable String id) {
		try {
			
			Query query1 = new Query();
			query1.addCriteria(Criteria.where("id").is(id));
			
			if(mongoTemplate.remove(query1, Post.class).getDeletedCount() == 1) {
				return new Notification("Post is deleted!",LocalDateTime.now());
			}
			else {

				return new Notification("Post does not exist!",LocalDateTime.now());
			}
			
		}
		
		catch(Exception e) { 
			
			return new Notification("Post not deleted!",LocalDateTime.now());
			
		}
		
	}
	
	
	@GetMapping("/getAllPostsbyGame/{game}")
	public List<Post> getAllPostsbyCategory(@PathVariable String game){
		
		
		Query query1 = new Query();
		query1.addCriteria(Criteria.where("game").is(game));

		List<Post> questionList = mongoTemplate.find(query1, Post.class);
		return questionList;
		
	}
	
	@GetMapping("/getAllRepliessbyPost/{postid}")
	public List<Reply> getReplybyPost(@PathVariable String postid){
		
		
		Query query2 = new Query();
		query2.addCriteria(Criteria.where("postId").is(postid));

		List<Reply> answerList = mongoTemplate.find(query2, Reply.class);
		return answerList;
		
	}
	
	
	
	@DeleteMapping("/deleteReplybyId/{replyId}")
	public Notification deleteReplybyId(@PathVariable String replyId) {
		
		try {
			
			Optional<Reply> replyOptional = replyRepo.findById(replyId);
			
			if (replyOptional.isPresent()) {
				
				replyRepo.deleteById(replyId);
				return new Notification("Reply with id: " + replyId + " is deleted from database!", LocalDateTime.now());
			}
			return new Notification("Reply with id: "+ replyId + " does not exist!", LocalDateTime.now());
			
			
		}catch(Exception e) {
			return new Notification("Reply could not be deleted", LocalDateTime.now());
		}
		
	}

	
	
	@GetMapping("/getAllRepliesOfaUser/{userName}")
	public List<Reply> getAllRepliessOfaUser(@PathVariable String userName) {
		
		List<Reply> replyList = replyRepo.findByUserName(userName);
		return replyList;
	}
	
	
	@DeleteMapping("/deleteAllPosts")
	public Notification deletePosts() {
		
		try {
			postRepo.deleteAll();
			return new Notification("All posts are deleted!", LocalDateTime.now());
			
		}
		
		catch(Exception e) {
			
			return new Notification("All posts could not be deleted!", LocalDateTime.now());
			
		}
	}
	@DeleteMapping("/deleteAllReplies")
	public Notification deleteAllReplies() {
		
		try {
			replyRepo.deleteAll();
			return new Notification("All replies are deleted!", LocalDateTime.now());
			
		}
		
		catch(Exception e) {
			
			return new Notification("All replies could not be deleted!", LocalDateTime.now());
			
		}
	}
}
