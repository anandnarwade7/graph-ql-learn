package com.graphql.learn.GraphQL.books;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

	private BookRepository bookRepository;

	@Autowired
	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}
	
	
	public Books addBook(Books book) {
		return bookRepository.save(book);
	}
	
	public List<Books> getAllBook() {
		return bookRepository.findAll();
	}
	
	public Books getBook(long bookId) {
		return bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book you are searching for is not found"));
	}
	
}
