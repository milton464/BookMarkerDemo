package com.bookmarker.repository;


import java.util.Optional;

import com.bookmarker.model.Book;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface BookRepository extends JpaRepository<Book, Long>{

	@Query("SELECT b from Book b where b.title =:bookName")
	Optional<Book> findBookByName(@Param("bookName") String bookName);
	
	@Query(value =  "SELECT * from books b where b.title =:bookName", nativeQuery = true)
	Optional<Book> findBookByNames(@Param("bookName") String bookName);
	
}
