package com.jeferson.workshopmongo.services;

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
}
