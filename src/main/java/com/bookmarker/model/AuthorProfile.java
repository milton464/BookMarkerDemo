package com.bookmarker.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "author_profile")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AuthorProfile implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private Long id;

	private String bio;
	private String website;
	private String location;
	
	@OneToOne
	@JoinColumn(name = "author_id")
	private Author author;
}
