package com.bookmarker.service;

import com.bookmarker.model.Author;
import com.bookmarker.model.Book;
import com.bookmarker.repository.AuthorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorBookService {

	@Autowired
	private AuthorRepository authorRepository;
	
	public Author insertAuthorBooks() {
		
		Author jn = new Author();
		jn.setName("Joana Nimar");
		jn.setAge(34);
		jn.setGender("Male");
		Book jn01 = new Book();
		jn01.setIsbn("001-JN");
		jn01.setTitle("A History of Ancient Prague");
		Book jn02 = new Book();
		jn02.setIsbn("002-JN");
		jn02.setTitle("A People's History");
		Book jn03 = new Book();
		jn03.setIsbn("003-JN");
		jn03.setTitle("World History");
		
		jn.addBook(jn01);
		jn.addBook(jn02);
		jn.addBook(jn03);
		
		Author author = authorRepository.save(jn);
		return author;
	}
	
}
