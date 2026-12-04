package com.jeferson.workshopmongo.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
    
    @GetMapping(value = "/titlesearch")
    public ResponseEntity<List<PostDTO>> findByTitle(
    		@RequestParam(defaultValue = "")String text){
    	List<PostDTO> list = postService.findByTitle(text);
    	return ResponseEntity.ok().body(list);
    }
    
    @GetMapping(value = "/fullsearch")
    public ResponseEntity<List<PostDTO>> fullSearch(
    		@RequestParam(defaultValue = "")String text,
    		@RequestParam(defaultValue = "")String start,
    		@RequestParam(defaultValue = "")String end){
    	List<PostDTO> list = postService.fullSearch(text, start, end);
    	return ResponseEntity.ok().body(list);
    }
}
