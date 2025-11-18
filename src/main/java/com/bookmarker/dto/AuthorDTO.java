package com.bookmarker.dto;

import java.io.Serializable;
import java.util.List;

import com.bookmarker.model.Book;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class AuthorDTO implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Long id;

	private int age;

	private String name;

	private String gender;
	
	private List<BookDTO> books;
}
