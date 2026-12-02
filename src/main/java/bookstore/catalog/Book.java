package bookstore.catalog;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

import org.javamoney.moneta.Money;
import org.salespointframework.catalog.Product;

@Entity
public class Book extends Product {

	public static enum BookType {
		HARDCOVER, PAPERBACK;
	}

	private String author, genre, image;
	private BookType type;

	@OneToMany(cascade = CascadeType.ALL)
	private List<Comment> comments = new ArrayList<>();

	@SuppressWarnings({ "unused", "deprecation" })
	private Book() {}

	public Book(String name, String image, Money price, String author, String genre, BookType type) {
		super(name, price);
		this.image = image;
		this.author = author;
		this.genre = genre;
		this.type = type;
	}

	public String getAuthor() {
		return author;
	}

	public String getGenre() {
		return genre;
	}

	public void addComment(Comment comment) {
		comments.add(comment);
	}

	public Iterable<Comment> getComments() {
		return comments;
	}

	public String getImage() {
		return image;
	}

	public BookType getType() {
		return type;
	}
}
