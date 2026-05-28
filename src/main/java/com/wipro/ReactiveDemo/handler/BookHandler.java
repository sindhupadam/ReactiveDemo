package com.wipro.ReactiveDemo.handler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.wipro.ReactiveDemo.model.Book;
import com.wipro.ReactiveDemo.service.BookService;

import reactor.core.publisher.Mono;

@Component
public class BookHandler {

    @Autowired
    private BookService service;

    // Get all books
    public Mono<ServerResponse> getAllBooks(ServerRequest request) {

        return ServerResponse.ok()
                .body(service.getBook(), Book.class);
    }

    // Get single book by id
    public Mono<ServerResponse> getBookById(ServerRequest request) {

        Long id = Long.parseLong(request.pathVariable("id"));

        return ServerResponse.ok()
                .body(service.getSingleBook(id), Book.class);
    }

    // Add new book
    public Mono<ServerResponse> addBook(ServerRequest request) {

        Mono<Book> bookMono = request.bodyToMono(Book.class);

        return bookMono.flatMap(book ->
                ServerResponse.ok()
                        .body(service.addBook(book), Book.class));
    }

    // Update book
    public Mono<ServerResponse> updateBook(ServerRequest request) {

        Long id = Long.parseLong(request.pathVariable("id"));

        Mono<Book> bookMono = request.bodyToMono(Book.class);

        return bookMono.flatMap(book ->
                ServerResponse.ok()
                        .body(service.updateBook(id, book), Book.class));
    }

    // Delete book
    public Mono<ServerResponse> deleteBook(ServerRequest request) {

        Long id = Long.parseLong(request.pathVariable("id"));

        return ServerResponse.ok()
                .body(service.deleteBook(id), Void.class);
    }
}