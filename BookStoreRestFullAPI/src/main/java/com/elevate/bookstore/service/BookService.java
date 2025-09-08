package com.elevate.bookstore.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.elevate.bookstore.entity.Book;

public interface BookService {
	
	Page<Book> findAll(Pageable pageable);
	Page<Book> findByTitle(String title, Pageable pageable);
	Book findById(Long id);
	Book save(Book book);
	Book update(Long id, Book updatedBook);
	void deleteById(Long id);

}
