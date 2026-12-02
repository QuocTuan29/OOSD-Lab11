package bookstore.catalog;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Comment {

	private @Id @GeneratedValue long id;

	private String text;
	private int rating;
	private LocalDateTime date;

	@SuppressWarnings("unused")
	private Comment() {}

	public Comment(String text, int rating, LocalDateTime dateTime) {
		this.text = text;
		this.rating = rating;
		this.date = dateTime;
	}

	public long getId() {
		return id;
	}

	public String getText() {
		return text;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public int getRating() {
		return rating;
	}

	@Override
	public String toString() {
		return text;
	}
}
