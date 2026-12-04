package com.tca.service;

import java.util.List;

import com.tca.entity.Book;

public interface BookService {
	
	
	  public Book addBook(Book book);
	  
	  public Book getBookById(Integer id);
	  
	  public List<Book> getAllBooks();
	  
	  void deleteBookId(Integer id);

}
