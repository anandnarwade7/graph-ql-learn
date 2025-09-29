package com.graphql.learn.GraphQL.books;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/book/")
public class BookController {

	private BookService bookService;

	@Autowired
	public BookController(BookService bookService) {
		this.bookService = bookService;
	}

	@PostMapping("/addbook")
	public Books addBook(@RequestBody Books book) {
		Books newBook = bookService.addBook(book);
		return newBook;
	}

	@GetMapping("/allbooks")
	public List<Books> getAllBooks() {
		List<Books> books = bookService.getAllBook();
		return books;
	}

	@GetMapping("/getbyid/{bookId}")
	public Books getBooks(@PathVariable long bookId) {
		Books book = bookService.getBook(bookId);
		return book;
	}

}
