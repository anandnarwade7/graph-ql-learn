package com.graphql.learn.GraphQL.books;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
public class Books {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String title;
	private String description;
	private String author;
	private double price;
	private int pages;

	public long getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getDescription() {
		return description;
	}

	public String getAuthor() {
		return author;
	}

	public double getPrice() {
		return price;
	}

	public int getPages() {
		return pages;
	}

	public void setId(long id) {
		this.id = id;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void setPages(int pages) {
		this.pages = pages;
	}

	public Books(long id, String title, String description, String author, double price, int pages) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.author = author;
		this.price = price;
		this.pages = pages;
	}

	public Books() {
	}

	@Override
	public String toString() {
		return "Books [id=" + id + ", title=" + title + ", description=" + description + ", author=" + author
				+ ", price=" + price + ", pages=" + pages + "]";
	}

}
