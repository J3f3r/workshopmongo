package com.jeferson.workshopmongo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jeferson.workshopmongo.models.dto.PostDTO;
import com.jeferson.workshopmongo.services.PostService;

@RestController
@RequestMapping(value = "/posts")
public class PostController {
	
	private final PostService postService;

    PostController(PostService postService) {
        this.postService = postService;
    }
    
    @GetMapping(value = "/{id}")
    ResponseEntity<PostDTO> finfByid(@PathVariable String id){
    	PostDTO obj = postService.findById(id);
    	return ResponseEntity.ok().body(obj);
    }
}
