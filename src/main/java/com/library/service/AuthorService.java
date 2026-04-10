package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    // CREATE
    public Author saveAuthor(Author author) {
        return authorRepository.save(author);
    }

    // READ ALL
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // READ ONE
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + id));
    }

    // UPDATE
    public Author updateAuthor(Long id, Author updatedAuthor) {
        Author existing = getAuthorById(id);
        existing.setName(updatedAuthor.getName());
        existing.setEmail(updatedAuthor.getEmail());
        return authorRepository.save(existing);
    }

    // DELETE
    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }
}
