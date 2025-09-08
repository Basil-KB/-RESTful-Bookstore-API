package com.elevate.bookstore.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.elevate.bookstore.entity.Book;
import com.elevate.bookstore.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	BookRepository bookRepository;
	
	@Override
	public Page<Book> findAll(Pageable pageable) {
		 return bookRepository.findAll(pageable);
	}

	@Override
	public Page<Book> findByTitle(String title, Pageable pageable) {
		 return bookRepository.findByTitleContainingIgnoreCase(title, pageable);
	}

	@Override
	public Book findById(Long id) {
		return bookRepository.findById(id)
                .orElseThrow(
           () -> new EntityNotFoundException("Book not found with id " + id));
	}

	@Override
	public Book save(Book book) {
		  return bookRepository.save(book);
	}

	@Override
	public Book update(Long id, Book updatedBook) {
		Book book = findById(id);
        book.setTitle(updatedBook.getTitle());
        book.setIsbn(updatedBook.getIsbn());
        book.setPublishedDate(updatedBook.getPublishedDate());
        book.setAuthor(updatedBook.getAuthor());
        return bookRepository.save(book);
	}

	@Override
	public void deleteById(Long id) {
		  bookRepository.deleteById(id);
		
	}

}
