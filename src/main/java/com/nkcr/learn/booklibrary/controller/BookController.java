package com.nkcr.learn.booklibrary.controller;

import com.nkcr.learn.booklibrary.model.Book;
import com.nkcr.learn.booklibrary.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    @GetMapping
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id){
        return bookService.getBookById(id);
    }
    @GetMapping("/genre/{genre}")
    public List<Book> getBookByGenre(@PathVariable String genre){
        return bookService.getBookByGenre(genre);
    }
    @GetMapping("/expensive/{price}")
    public List<Book> getBookByExpense(@PathVariable double price){
        return bookService.getBooksByExpensive(price);
    }
    @PostMapping
    public Book addBook(@RequestBody Book book){
        return bookService.addBook(book);
    }

    @PutMapping("/{id}")
    public Book updateBookById(@PathVariable int id, @RequestBody Book updatedBook){
        return bookService.updateBookById(id, updatedBook);
    }
    @DeleteMapping("/{id}")
    public void removeBookById(@PathVariable int id){
        bookService.removeBookById(id);
    }

}
