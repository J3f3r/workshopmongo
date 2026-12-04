package com.jeferson.workshopmongo.services;

import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.jeferson.workshopmongo.models.dto.PostDTO;
import com.jeferson.workshopmongo.models.entities.Post;
import com.jeferson.workshopmongo.repositories.PostRepository;
import com.jeferson.workshopmongo.services.exceptions.ResourceNotFoundException;

@Service
public class PostService {

	private final PostRepository postRepository;

	PostService(PostRepository postRepository) {
		this.postRepository = postRepository;
	}
	
	public PostDTO findById(String id) {
		Post entity = getEntityById(id);
		return new PostDTO(entity);
	}
	
	private Post getEntityById(String id) {
		Optional<Post> result = postRepository.findById(id);
		return result.orElseThrow(() -> new ResourceNotFoundException("Objeto não encontrado"));
	}
	
	public List<PostDTO> findByTitle(String text) {// aqui chama qlqr metodo do PostRepository
		List<Post> list = postRepository.searchTitle(text);
		return list.stream().map(x -> new PostDTO(x)).collect(Collectors.toList());
	}
	
	public List<PostDTO> fullSearch(String text, String start, String end){
		Instant startMoment = convertMoment(start, Instant.ofEpochMilli(0L));
		Instant endMoment = convertMoment(end, Instant.now());
		
		List<Post> list = postRepository.fullSearch(text, startMoment, endMoment);
		return list.stream().map(x -> new PostDTO(x)).collect(Collectors.toList());
	}

	private Instant convertMoment(String originalString, Instant alternative) {
		try {
			return Instant.parse(originalString);
		}
		catch(DateTimeParseException e) {
			return alternative;
		}
	}
}
