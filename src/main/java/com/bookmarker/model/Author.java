package com.bookmarker.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "authors")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Author implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private int age;
	
	private String name;
	
	private String gender;
	
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "author")
	private List<Book> books = new ArrayList<>();
	
	@OneToOne(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	private AuthorProfile authorProfile;
	
	public void addBook(Book book) {
		this.books.add(book);
		book.setAuthor(this);
	}
	
	public void removeBook(Book book) {
		book.setAuthor(null);
		this.books.remove(book);
	}
}
