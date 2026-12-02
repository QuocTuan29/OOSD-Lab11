package bookstore.catalog;

import static org.salespointframework.core.Currencies.*;

import bookstore.catalog.Book.BookType;

import org.javamoney.moneta.Money;
import org.salespointframework.core.DataInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

@Component
@Order(20)
class CatalogDataInitializer implements DataInitializer {

	private static final Logger LOG = LoggerFactory.getLogger(CatalogDataInitializer.class);

	private final BookCatalog bookCatalog;

	CatalogDataInitializer(BookCatalog bookCatalog) {
		Assert.notNull(bookCatalog, "BookCatalog must not be null!");
		this.bookCatalog = bookCatalog;
	}

	@Override
	public void initialize() {
		if (bookCatalog.findAll().iterator().hasNext()) {
			return;
		}

		LOG.info("Creating default catalog entries.");

		bookCatalog.save(new Book("Clean Code", "cleancode", Money.of(29.99, EURO), "Robert C. Martin", "Software Engineering", BookType.HARDCOVER));
		bookCatalog.save(new Book("Design Patterns", "designpatterns", Money.of(39.99, EURO), "Erich Gamma et al.", "Software Engineering", BookType.HARDCOVER));
		bookCatalog.save(new Book("The Pragmatic Programmer", "pragmatic", Money.of(34.99, EURO), "Andrew Hunt, David Thomas", "Software Engineering", BookType.HARDCOVER));
		bookCatalog.save(new Book("Effective Java", "effectivejava", Money.of(44.99, EURO), "Joshua Bloch", "Programming", BookType.HARDCOVER));
		bookCatalog.save(new Book("Refactoring", "refactoring", Money.of(42.99, EURO), "Martin Fowler", "Software Engineering", BookType.HARDCOVER));
		bookCatalog.save(new Book("Domain-Driven Design", "ddd", Money.of(49.99, EURO), "Eric Evans", "Architecture", BookType.HARDCOVER));

		bookCatalog.save(new Book("Harry Potter and the Philosopher's Stone", "hp1", Money.of(12.99, EURO), "J.K. Rowling", "Fantasy", BookType.PAPERBACK));
		bookCatalog.save(new Book("The Hobbit", "hobbit", Money.of(14.99, EURO), "J.R.R. Tolkien", "Fantasy", BookType.PAPERBACK));
		bookCatalog.save(new Book("1984", "1984", Money.of(9.99, EURO), "George Orwell", "Dystopian", BookType.PAPERBACK));
		bookCatalog.save(new Book("To Kill a Mockingbird", "mockingbird", Money.of(11.99, EURO), "Harper Lee", "Classic", BookType.PAPERBACK));
		bookCatalog.save(new Book("The Great Gatsby", "gatsby", Money.of(10.99, EURO), "F. Scott Fitzgerald", "Classic", BookType.PAPERBACK));
		bookCatalog.save(new Book("Pride and Prejudice", "pride", Money.of(8.99, EURO), "Jane Austen", "Romance", BookType.PAPERBACK));

		LOG.info("Default catalog entries created.");
	}
}
