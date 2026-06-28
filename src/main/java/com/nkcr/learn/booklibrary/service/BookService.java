package com.nkcr.learn.booklibrary.service;

import com.nkcr.learn.booklibrary.exception.BookNotFoundException;
import com.nkcr.learn.booklibrary.model.Book;
import com.nkcr.learn.booklibrary.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book addBook(Book book){
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book getBookById(int id){
        return bookRepository.findById(id).orElseThrow(()->new BookNotFoundException(id));
    }

    public List<Book> getBookByGenre(String genre){
        List<Book> books = new ArrayList<>();
        for (Book s : getAllBooks()) {
            if(s.getGenre().equals(genre))
                    books.add(s);
        }
        return books;
    }
    public Book updateBookById(int id, Book updatedBook){
        Book book = bookRepository.findById(id).orElseThrow(()-> new BookNotFoundException(id));

            book.setAuthor(updatedBook.getAuthor());
            book.setPrice(updatedBook.getPrice());
            book.setTitle(updatedBook.getTitle());
            book.setGenre(updatedBook.getGenre());
            return bookRepository.save(book);
    }
    public void removeBookById(int id){
        if(!bookRepository.existsById(id))
            throw new BookNotFoundException(id);
        bookRepository.deleteById(id);
    }
    public List<Book> getBooksByExpensive(double expensive){
        List<Book> books = new ArrayList<>();
        for(Book b : bookRepository.findAll()){
            if(b.getPrice()>expensive)
                books.add(b);
        }
        return books;
    }
}
