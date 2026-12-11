package com.tca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tca.entity.Book;
import com.tca.exception.BookAlreadyExistException;
import com.tca.exception.BookNotFoundException;
import com.tca.repository.BookRepository;

@Service("bookService")
public class BookServiceImpl implements BookService {

	@Autowired
	private BookRepository bookRepository;

	@Override
	public Book addBook(Book book) {

		if (bookRepository.existsById(book.getId())) {

			throw new BookAlreadyExistException("Book with ID:" + book.getId() + "Is ALready Present");
		} else {

			return bookRepository.save(book);
		}

	}

	@Override
	public Book getBookById(Integer id) {

		if (bookRepository.existsById(id)) {

			return bookRepository.findById(id).get();
			
		} else {

			throw new BookNotFoundException("Book with ID:" + id+ "Is Not Found");
		}

	}

	@Override
	public List<Book> getAllBooks() {

		return bookRepository.findAll();
	}

	@Override
	public void deleteBookId(Integer id) {

		if (bookRepository.existsById(id)) {

			bookRepository.deleteById(id);
			
		} else {

			throw new BookNotFoundException("Book with ID:" + id+ "Is Not Found");
		}
		
	}

}
