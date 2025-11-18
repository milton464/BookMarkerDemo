package com.bookmarker.mapper;

import java.util.List;

import com.bookmarker.dto.AuthorDTO;
import com.bookmarker.dto.BookDTO;
import com.bookmarker.model.Author;
import com.bookmarker.model.Book;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface SimpleMapper {
	
	public static final SimpleMapper INSTANCE = Mappers.getMapper(SimpleMapper.class);

	@Mapping(target = "books", ignore = true)
	AuthorDTO toDTO(Author author);

    List<AuthorDTO> toDTOList(List<Author> authors);

    List<BookDTO> toDTOBookList(List<Book> books);

    @Mapping(target = "author", ignore = true)
	BookDTO toBookDTO(Book book);	
	
}
	