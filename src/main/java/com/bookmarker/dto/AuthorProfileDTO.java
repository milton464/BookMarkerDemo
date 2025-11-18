package com.bookmarker.dto;

import java.io.Serializable;

import jakarta.persistence.Entity;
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
public class AuthorProfileDTO implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Long id;

	private String bio;
	private String website;
	private String location;
}
