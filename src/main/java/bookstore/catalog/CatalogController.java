package bookstore.catalog;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import bookstore.catalog.Book.BookType;

import java.time.LocalDateTime;

import org.hibernate.validator.constraints.Range;
import org.salespointframework.inventory.InventoryItem;
import org.salespointframework.inventory.UniqueInventory;
import org.salespointframework.inventory.UniqueInventoryItem;
import org.salespointframework.quantity.Quantity;
import org.salespointframework.time.BusinessTime;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
class CatalogController {

	private static final Quantity NONE = Quantity.of(0);

	private final BookCatalog catalog;
	private final UniqueInventory<UniqueInventoryItem> inventory;
	private final BusinessTime businessTime;

	CatalogController(BookCatalog bookCatalog, UniqueInventory<UniqueInventoryItem> inventory,
			BusinessTime businessTime) {
		this.catalog = bookCatalog;
		this.inventory = inventory;
		this.businessTime = businessTime;
	}

	@GetMapping("/search")
	String search(@org.springframework.web.bind.annotation.RequestParam(value = "q", required = false, defaultValue = "") String q, Model model) {
		if (q == null || q.isBlank()) {
			model.addAttribute("catalog", catalog.findAll());
		} else {
			model.addAttribute("catalog", catalog.findByNameContainingIgnoreCase(q.trim()));
		}
		model.addAttribute("title", "catalog.search.title");
		model.addAttribute("query", q);
		return "catalog";
	}

	@GetMapping("/hardcovers")
	String hardcoverCatalog(Model model) {
		model.addAttribute("catalog", catalog.findByType(BookType.HARDCOVER));
		model.addAttribute("title", "catalog.hardcover.title");
		return "catalog";
	}

	@GetMapping("/paperbacks")
	String paperbackCatalog(Model model) {
		model.addAttribute("catalog", catalog.findByType(BookType.PAPERBACK));
		model.addAttribute("title", "catalog.paperback.title");
		return "catalog";
	}

	@GetMapping("/book/{book}")
	String detail(@PathVariable Book book, Model model, CommentAndRating form) {
		var quantity = inventory.findByProductIdentifier(book.getId())
				.map(InventoryItem::getQuantity)
				.orElse(NONE);

		model.addAttribute("book", book);
		model.addAttribute("quantity", quantity);
		model.addAttribute("orderable", quantity.isGreaterThan(NONE));

		return "detail";
	}

	@PostMapping("/book/{book}/comments")
	public String comment(@PathVariable Book book, @Valid CommentAndRating form, Errors errors) {
		if (errors.hasErrors()) {
			return "detail";
		}

		book.addComment(form.toComment(businessTime.getTime()));
		catalog.save(book);

		return "redirect:/book/" + book.getId();
	}

	record CommentAndRating(@NotEmpty String comment,
							@Range(min = 1, max = 5) Integer rating) {

		Comment toComment(LocalDateTime time) {
			return new Comment(comment(), rating(), time);
		}
	}
}
