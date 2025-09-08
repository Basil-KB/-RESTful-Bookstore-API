package com.elevate.bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elevate.bookstore.entity.Author;
import com.elevate.bookstore.repository.AuthorRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AuthorServiceImpl  implements AuthorService {
	@Autowired
	AuthorRepository authorRepository;
	
	@Override
	public List<Author> findAll() {
		return authorRepository.findAll();
	}

	@Override
	public Author findById(Long id) {
		 return authorRepository.findById(id)
	                .orElseThrow(
	         () -> new EntityNotFoundException("Author not found with id " + id));
	}

	@Override
	public Author save(Author author) {
		  return authorRepository.save(author);
	}

	@Override
	public Author update(Long id, Author updatedAuthor) {
		Author author = findById(id);
        author.setName(updatedAuthor.getName());
        if (updatedAuthor.getBio() != null && !updatedAuthor.getBio().trim().isEmpty()) {
            author.setBio(updatedAuthor.getBio());
        }
        // Optional: handle updating books if needed
        return authorRepository.save(author);
	}

	@Override
	public void deleteById(Long id) {
		 authorRepository.deleteById(id);
		
	}

}
