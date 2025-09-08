package com.elevate.bookstore.service;

import java.util.List;
import com.elevate.bookstore.entity.Author;


public interface AuthorService {
	List<Author> findAll();
	Author findById(Long id);
	Author save(Author author);
	Author update(Long id, Author updatedAuthor);
	void deleteById(Long id);
	
}
