package com.tca.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tca.entity.Book;
import com.tca.exception.BookAlreadyExistException;
import com.tca.exception.BookNotFoundException;
import com.tca.service.BookService;
import com.tca.util.JwtUtil;

@RestController
public class BookRestController {
	
	@Autowired
	private BookService bookService;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtUtil jwtUtil;
	
	@PostMapping("/login")
	public ResponseEntity<JwtResponse>login(@RequestBody AuthRequest authRequest){
		
		Authentication authentication =
		        authenticationManager.authenticate(
		            new UsernamePasswordAuthenticationToken(authRequest.getUsername(),authRequest.getPassword())
		        );
		
		String token=jwtUtil.generateToken(authRequest.getUsername());
		JwtResponse jwtResponse=new JwtResponse(authRequest.getUsername(),token);
		return new ResponseEntity<JwtResponse>(jwtResponse,HttpStatus.OK);
	}
	
	@GetMapping(value="/{id}")
	public ResponseEntity<Book> getBookById(@PathVariable Integer id){
		
		Book book=bookService.getBookById(id);
		return new ResponseEntity<Book>(book,HttpStatus.OK);
	}
	

	@GetMapping(value="/books")
	public ResponseEntity<List<Book>> getBoooks(){
		
		return new ResponseEntity<List<Book>>(bookService.getAllBooks(),HttpStatus.OK);
	}
	
	
	@PostMapping(value="/add")
	public ResponseEntity<Book> addBook(@RequestBody Book book){
		
		Book updatedBook=bookService.addBook(book);
		
		return new ResponseEntity<Book>(updatedBook,HttpStatus.CREATED);
				
		
	}
	
	@DeleteMapping(value="/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable Integer id){
		
		bookService.deleteBookId(id);
		return new ResponseEntity<Void>(HttpStatus.OK);
		
	}
	
	
	
	
	
	
	
	
	
	
	// Local Exception handler 
	
	@ExceptionHandler(BookNotFoundException.class)
	public ResponseEntity<String>HandleBookNotFoundException(BookAlreadyExistException ex){
		
		return new ResponseEntity<String>("ERROR :"+ex.getMessage(),HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(BookAlreadyExistException.class)
	public ResponseEntity<String>HandleBookAlreadyExistException(BookAlreadyExistException ex){
		
		return new ResponseEntity<String>("ERROR :"+ex.getMessage(),HttpStatus.CONFLICT);
		
	}
	

	
	

}
