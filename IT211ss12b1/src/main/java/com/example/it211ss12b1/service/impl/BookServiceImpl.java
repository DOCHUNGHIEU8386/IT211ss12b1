package com.example.it211ss12b1.service.impl;

import com.example.it211ss12b1.exception.ResourceNotFoundException;
import com.example.it211ss12b1.model.Book;
import com.example.it211ss12b1.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final List<Book> books = new ArrayList<>();

    private Long currentId = 1L;

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Book findById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found"));
    }

    @Override
    public Book save(Book book) {

        book.setId(currentId++);
        books.add(book);

        return book;
    }

    @Override
    public Book update(Long id, Book updatedBook) {

        Book book = findById(id);

        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setPrice(updatedBook.getPrice());

        return book;
    }

    @Override
    public void delete(Long id) {

        Book book = findById(id);

        books.remove(book);
    }
}