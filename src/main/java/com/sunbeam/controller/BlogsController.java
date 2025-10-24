package com.sunbeam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sunbeam.entity.Blogs;
import com.sunbeam.service.BlogsService;

@RestController
@RequestMapping("/api/blogs")
public class BlogsController {

	@Autowired
	private BlogsService blogsservice;
	
	@PostMapping("/create")
	public ResponseEntity<?> createblog(@RequestBody Blogs blog){
		Blogs created = blogsservice.createblog(blog);
		return ResponseEntity.ok(created);
	}
	
	@GetMapping("/all")
	public ResponseEntity<?> viewBlogs(@PathVariable int Id){
		return ResponseEntity.ok(blogsservice.getBlogByUser(Id));
	}
	
	@PutMapping("/edit")
	public ResponseEntity<?> editblog(@PathVariable int Id,@RequestBody Blogs blog){
		Blogs edited = blogsservice.updateblog(Id,blog);
		return ResponseEntity.ok(edited);
		
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteblog(@PathVariable int Id){
		blogsservice.deleteblog(Id);
		return ResponseEntity.ok("Blog deleted");
	}
	@GetMapping("/search")
	public ResponseEntity<?> searchblogs(@RequestParam String keyword){
		return ResponseEntity.ok(blogsservice.searchblogs(keyword));
		
	}
}
