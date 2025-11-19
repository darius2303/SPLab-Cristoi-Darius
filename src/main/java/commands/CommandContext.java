package commands;

import model.ApiBook;
import service.BooksService;

public class CommandContext {
    public final BooksService booksService;
    public final Long id;
    public final ApiBook apiBook;

    public CommandContext(BooksService booksService, Long id, ApiBook apiBook) {
        this.booksService = booksService;
        this.id = id;
        this.apiBook = apiBook;
    }
}
