package commands;

import model.Book;
import service.BooksService;

public class CommandContext {
    public final BooksService booksService;
    public final Long id;
    public final Book book;

    public CommandContext(BooksService booksService, Long id, Book book) {
        this.booksService = booksService;
        this.id = id;
        this.book = book;
    }
}
