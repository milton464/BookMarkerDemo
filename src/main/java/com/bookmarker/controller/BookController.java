package com.bookmarker.controller;

import java.util.List;
import java.util.Optional;

import com.bookmarker.mapper.SimpleMapper;
import com.bookmarker.model.Book;
import com.bookmarker.repository.BookRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
public class BookController {

	@Autowired
	private BookRepository bookRepository;

	@GetMapping("/lists")
	public ResponseEntity<?> getBookLists() {
		List<Book> bookList = bookRepository.findAll();
		SimpleMapper.INSTANCE.toDTOBookList(bookList).forEach(book->{
			System.out.println(book.getAuthor());
		});
		return ResponseEntity.status(HttpStatus.OK).body(SimpleMapper.INSTANCE.toDTOBookList(bookList));
	}

	@GetMapping("/{title}")
	public ResponseEntity<?> getBookByTitle(@PathVariable("title") String title) {
//		Optional<Book> book = bookRepository.findBookByName(title);
		Optional<Book> book = bookRepository.findBookByNames(title);
		System.out.println("Author............."+ SimpleMapper.INSTANCE.toBookDTO(book.get()).getAuthor());
		return ResponseEntity.status(HttpStatus.OK).body(SimpleMapper.INSTANCE.toBookDTO(book.orElse(null)));
	}

}
