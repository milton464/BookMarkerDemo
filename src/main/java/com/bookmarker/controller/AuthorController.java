package com.bookmarker.controller;

import java.util.List;
import java.util.Optional;

import com.bookmarker.dto.AuthorDTO;
import com.bookmarker.mapper.SimpleMapper;
import com.bookmarker.model.Author;
import com.bookmarker.repository.AuthorRepository;
import com.bookmarker.service.AuthorBookService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/authors")
public class AuthorController {

	@Autowired
	private AuthorBookService authorBookService;
	
	@Autowired
	private AuthorRepository authorRepository;
	
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getAuthors(@PathVariable("id") Long id){
		Optional<Author> author = authorRepository.findById(id);
		return ResponseEntity.status(HttpStatus.OK).body(author.orElse(null));
	}
	
	@GetMapping("/list")
    public List<AuthorDTO> getAuthors() {
        List<Author> authors = authorRepository.findAll();
        return SimpleMapper.INSTANCE.toDTOList(authors);
    }

	@GetMapping("/insert")
	public ResponseEntity<AuthorDTO> addBooks(){
		Author author = authorBookService.insertAuthorBooks();
		return ResponseEntity.status(HttpStatus.OK).body(SimpleMapper.INSTANCE.toDTO(author));
	}
	
}
