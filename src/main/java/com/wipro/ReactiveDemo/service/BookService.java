package com.wipro.ReactiveDemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.ReactiveDemo.model.Book;
import com.wipro.ReactiveDemo.repository.BookRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    // Get all books
    public Flux<Book> getBook() {

        return repo.findAll();
    }

    // Get single book
    public Mono<Book> getSingleBook(Long id) {

        return repo.findById(id);
    }

    // Add book
    public Mono<Book> addBook(Book obj) {

        return repo.save(obj);
    }

    // Update book
    public Mono<Book> updateBook(Long id, Book obj) {

        return repo.findById(id)
                .flatMap(existingBook -> {

                    existingBook.setName(obj.getName());
                    existingBook.setAuthor(obj.getAuthor());
                    existingBook.setPrice(obj.getPrice());

                    return repo.save(existingBook);
                });
    }

    // Delete book
    public Mono<Void> deleteBook(Long id) {

        return repo.deleteById(id);
    }
}