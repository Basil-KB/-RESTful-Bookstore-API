package com.elevate.bookstore.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Entity
@Table(name = "authors")
@Data
public class Author {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Author name is required")
    @Size(max = 255, message = "Name cannot exceed 255 characters")
    private String name;
   
   
    @Size(max = 2000, message = "Bio cannot exceed 2000 characters")
    private String bio;
    
    @PrePersist
    private void setDefaultBio() {
        if (bio == null || bio.trim().isEmpty()) {
            bio = "No bio available";
        }
    }

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference 
    private List<Book> books;

	
}