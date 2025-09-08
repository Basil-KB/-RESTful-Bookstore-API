package com.elevate.bookstore.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.elevate.bookstore.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
	 //method for filtering by title containing keyword (case insensitive)
    Page<Book> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
