package bookstore.catalog;

import bookstore.catalog.Book.BookType;

import org.salespointframework.catalog.Catalog;
import org.springframework.data.domain.Sort;
import org.springframework.data.util.Streamable;

public interface BookCatalog extends Catalog<Book> {

	static final Sort DEFAULT_SORT = Sort.sort(Book.class).by(Book::getId).descending();

	Streamable<Book> findByType(BookType type, Sort sort);

	default Streamable<Book> findByType(BookType type) {
		return findByType(type, DEFAULT_SORT);
	}

	/** Tìm sách theo tên (chứa chuỗi, không phân biệt hoa thường). */
	Streamable<Book> findByNameContainingIgnoreCase(String name);
}
